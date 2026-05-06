import os
import time
import pandas as pd
import requests

from lxml import etree


#os.chdir(r'C:\Users\Jiawei\Desktop\steam游戏爬虫')
headers = {
    'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36 Edg/131.0.0.0'
}



cookies = [
    {"name": "browserid", "value": "285509379893671496"},
    {"name": "timezoneOffset", "value": "28800,0"},
    {"name": "lastagecheckage", "value": "1-January-2004"},
    {"name": "recentapps", "value": '{"1329410":1733041800,"648800":1733041789,"292030":1733041787,"378649":1733041785,"378648":1733041449,"1091500":1733037944,"1086940":1733037937,"578080":1733036632,"730":1733035852,"1293830":1733035287}'},
    {"name": "steamCountry", "value": "JP|6df151e0062bbe8ae84f40058c656f79"},
    {"name": "ak_bmsc", "value": "6536F6EFBE0CF384CA322172E3E9EB56~000000000000000000000000000000~YAAQK9o4fYL5PouTAQAA4sTnoxp25Hx/8kTocaG+SOdPAojICRdji6NXJSxUiKsUU8ZqY74NmfZf76OnhaiE8y8n+mTsaYYCkz36MYQs51/Y/LVChTYAIYvqtySGCBpfBnlNiE14sxPWP2bMKXTNlR33LZIgSMD6N6fQnTvaeExYzeuzQ9p2QVJ7GMQE3yiEIlz20cJo1vKBD/TLcKwUdvOn8Ctvs3ZBRX4VCkkIZ2PmOfXPHW0EgNNtE0NBXkbDpYiHl7VXD0d5LiGl2VEDvQzUKmBOqQII+rKQYDd4Duot+vl47mvt8bQUGOxaFui4JUJuufPkaUeZJOtGBjMaFhV5j968rKFY/eMh2EAXcrrsfhIa6mVmWMD7ZVcW8C4YWM3J0Q=="},
    {"name": "steamLoginSecure", "value": "76561198893413050||eyAidHlwIjogIkpXVCIsICJhbGciOiAiRWREU0EiIH0.eyAiaXNzIjogInI6MDAwQ18yNTU1RUVGQ185NDBBMCIsICJzdWIiOiAiNzY1NjExOTg4OTM0MTMwNTAiLCAiYXVkIjogWyAid2ViOnN0b3JlIiBdLCAiZXhwIjogMTczMzcwOTc4NSwgIm5iZiI6IDE3MjQ5ODE2OTUsICJpYXQiOiAxNzMzNjIxNjk1LCAianRpIjogIjAwMTdfMjU3QkRBMjFfRTkzMUMiLCAib2F0IjogMTczMTIyMzE2NSwgInJ0X2V4cCI6IDE3NDk1MjEwNzksICJwZXIiOiAwLCAiaXBfc3ViamVjdCI6ICIxMTEuMS4xMjcuMjA1IiwgImlwX2NvbmZpcm1lciI6ICIxNjMuMTIzLjE5NS4xMzgiIH0._LajJNlFsB-gHfSoR9ZO1D15YFRZMwJtimMvjr4QJ5DkmdqfgFPItcqfdgZxdd6Er5fffBtc5XWbisk9oJjCCw"},
    {"name": "sessionid", "value": "8828b004460f6bd5a0dadd14"},
    {"name": "app_impressions", "value": "648800@1_7_7_230_150_2|2138330@1_7_7_230_150_2|699130@1_7_7_230_150_2|2677660@1_7_7_230_150_2|1091500@1_7_7_230_150_2|1643320@1_7_7_230_150_2|2344520@1_7_7_230_150_2|359550@1_7_7_230_150_2|1329410@1_7_7_230_150_2|518790@1_7_7_230_150_2|1623730@1_7_7_230_150_2|275850@1_7_7_230_150_2|2408820@1_7_7_230_150_2"}
]

# 将 cookies 列表转化为字典
cookies_dict = {cookie["name"]: cookie["value"] for cookie in cookies}



i = 1
data_rows = []  # 用来存储抓取到的数据
page = 400



# 提取数据
for url_page in range(1, page+1):
    url_head = "https://store.steampowered.com/search/?supportedlang=schinese&ndl=1&category1=1&page="
    url = url_head + str(url_page)
    response = requests.get(url, headers=headers, cookies=cookies_dict)

    content = response.content.decode('utf-8')
    element = etree.HTML(content)



    for k in range(1, 26):  # 避免重复抓取
        name = element.xpath(f'//*[@id="search_resultsRows"]/a[{k}]/div[2]/div[1]/span/text()')
        date = element.xpath(f'//*[@id="search_resultsRows"]/a[{k}]/div[2]/div[2]/text()')
        tooltip_html = element.xpath(f'//*[@id="search_resultsRows"]/a[{k}]/div[2]/div[3]/span/@data-tooltip-html')
        price = element.xpath(f'//*[@id="search_resultsRows"]/a[{k}]/div[2]/div[4]/div/div/div/div/text()')
        # 检查 xpath 查询是否有结果
        if tooltip_html:
            grade = tooltip_html[0].split('<br>')[0]
        else:
            grade = None

        if name and date and price:
            if len(price) >= 2:
                data_rows.append([*name, *date, grade, price[1].strip()])
            elif len(price) == 1:
                data_rows.append([*name, *date, grade, price[0].strip()])
    time.sleep(0.2)
    print('已爬取',url_page)

# 将数据保存到 Excel 文件
df = pd.DataFrame(data_rows[:page*25], columns=['name', 'date', 'grade','price'])
df.to_excel(f'排名前{page*25}（name,date,grade,price）.xlsx', index=False)


print("数据抓取完成")

