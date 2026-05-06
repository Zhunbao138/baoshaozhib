import os
import time
import pandas as pd
import requests
from selenium import webdriver
from selenium.webdriver.chrome.options import Options
from lxml import etree


#os.chdir(r'C:\Users\Jiawei\Desktop\steam游戏爬虫')
# 配置 Chrome 无头模式（可选）
chrome_options = Options()
chrome_options.add_argument("--headless")  # 无头模式（不显示浏览器窗口）
chrome_options.add_argument("--disable-gpu")

# 创建 WebDriver 实例（使用你下载的 chrome_driver 的路径）
driver = webdriver.Chrome(options=chrome_options)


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





# 假设 cookies 和 driver 已初始化

import requests


def get_game_type_from_api(app_id):
    url = f'http://store.steampowered.com/api/appdetails?appids={app_id}'
    response = requests.get(url)
    data = response.json()

    # 直接检查是否成功获取数据且游戏类型不为空
    genres = data.get(str(app_id), {}).get('data', {}).get('genres', [])

    if genres:
        return ', '.join(genre['description'] for genre in genres)

    return None


# 用于存储数据
data_rows = []
page = 1
app_ids = []
names = []

for url_page in range(1, page + 1):
    # 打开目标网页
    url_head = "https://store.steampowered.com/search/?supportedlang=schinese&ndl=1&category1=1&page="

    driver.get(url_head + str(url_page))
    # 添加 cookies
    for cookie in cookies:
        driver.add_cookie(cookie)
    driver.refresh()

    # 获取页面源代码并解析
    content = driver.page_source
    element = etree.HTML(content)

    # 清空当前页面的 gameID 和 name 列表
    page_app_ids = []
    page_names = []

    for k in range(1, 26):  # 每页最多 25 个游戏
        name = element.xpath(f'//*[@id="search_resultsRows"]/a[{k}]/div[2]/div[1]/span/text()')
        gameID = element.xpath(f'//*[@id="search_resultsRows"]/a[{k}]/@data-ds-appid')

        # 判断 gameID 是否有且只有一个有效值
        if len(gameID) == 1 and gameID[0].isdigit():  # 确保 gameID 是单个数字
            # 检查该 app_id 是否为 DLC
            app_id = int(gameID[0])
            page_app_ids.append(app_id)  # 添加游戏ID
            page_names.append(name[0].strip())  # 添加游戏名称
        else:
            print(f'游戏名称: {name}, gameID 无效或重复，跳过')

    # 将当前页面的数据添加到总数据列表
    app_ids.extend(page_app_ids)
    names.extend(page_names)

    time.sleep(0.2)
    print(f'已爬取第 {url_page} 页')

print('获取游戏类型中')
# 确保获取到所有游戏类型
game_types = [get_game_type_from_api(app_id) for app_id in app_ids]


# 将数据组合成行
for i in range(len(names)):
    data_row = [names[i], game_types[i]]  # 游戏名称和类型
    data_rows.append(data_row)

# 将数据保存到 Excel 文件。
df = pd.DataFrame(data_rows[:page * 25], columns=['name', 'gameType'])
df.to_excel(f'排名前{page * 25}（name, gameID）.xlsx', index=False)
# 关闭浏览器
driver.quit()

print("数据抓取完成")

