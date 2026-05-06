import time
import pandas as pd
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.chrome.options import Options
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from lxml import etree
from sqlalchemy import create_engine
from datetime import datetime

# 配置数据库连接
DB_USER = 'root'  # 替换为你的数据库用户名
DB_PASSWORD = 'Cny6662233'  # 替换为你的数据库密码
DB_HOST = 'localhost'  # 数据库地址
DB_PORT = 3306  # 数据库端口
DB_NAME = 'steam'  # 数据库名称

# 创建 MySQL 连接
engine = create_engine(f'mysql+pymysql://{DB_USER}:{DB_PASSWORD}@{DB_HOST}:{DB_PORT}/{DB_NAME}')

# 配置 Chrome 无头模式（可选）
chrome_options = Options()
chrome_options.add_argument("--headless")  # 无头模式（不显示浏览器窗口）
chrome_options.add_argument("--disable-gpu")

# 创建 WebDriver 实例
driver = webdriver.Chrome(options=chrome_options)

# 打开目标网页
url = "https://store.steampowered.com/charts/mostplayed"

def crawl_and_save():
    """
    爬取数据并保存到 MySQL 数据库
    """
    driver.get(url)

    # cookies 配置（如果需要，可以添加你的 cookies）
    cookies = [
        {"name": "browserid", "value": "285509379893671496"},
        {"name": "timezoneOffset", "value": "28800,0"},
        {"name": "recentapps","value": '{"730": 1731835841, "578080": 1731835442, "3164300": 1731835116, "2357570": 1731835038, "2334520": 1731229809, "872410": 1731221339 }'},
        {"name": "steamCountry", "value": "JP|831e70fa54360aba1ed89326d817b9ce"},
        {"name": "steamDidLoginRefresh", "value": "1733016494"},
        {"name": "ak_bmsc","value": "43DD7B673966CB112703D78E83B65D8B~000000000000000000000000000000~YAAQNto4fWS/IDuTAQAAsSPVfxlv8Q1I0W7KNN+3CG07WWpPETK+h6NQxexf4FxhcJL+KFS+zAXYXMhbEK6QevDvgPalxlr2Zrti0ebsalp15eaEm90CiWU1AY038ht6CxRCZURUK+ZmK5T3V9aImPiL5bKIw/MuShvlUWDIvRKvYjMKmwt2zv+bik40EzG51glFnlxfg171ctw+ndwUzJk7lh3t/2Rw2OCbWpSjuKn2+Mujjs6obTUvGNEIRZI171+xZlfVDRJRS95mQigh03ajJs16qoetwQhiSEh+T/J10wU+nhrmHwg7lXdGqteJCVTSdTeNl/0jceF7OjcFegyi8z0C1Whhl2/suhjatyWa/mC2ZDcneFt8P0a3qOQoID1aB+jb"},
        {"name": "steamLoginSecure","value": "76561198893413050||eyAidHlwIjogIkpXVCIsICJhbGciOiAiRWREU0EiIH0.eyAiaXNzIjogInI6MDAwQ18yNTU1RUVGQ185NDBBMCIsICJzdWIiOiAiNzY1NjExOTg4OTM0MTMwNTAiLCAiYXVkIjogWyAid2ViOnN0b3JlIiBdLCAiZXhwIjogMTczMzEwMzE1NywgIm5iZiI6IDE3MjQzNzY0OTQsICJpYXQiOiAxNzMzMDE2NDk0LCAianRpIjogIjAwMTdfMjU2RkZDODJfQTgxMjEiLCAib2F0IjogMTczMTIyMzE2NSwgInJ0X2V4cCI6IDE3NDk1MjEwNzksICJwZXIiOiAwLCAiaXBfc3ViamVjdCI6ICIxMTEuMS4xMjcuMjA1IiwgImlwX2NvbmZpcm1lciI6ICIxNjMuMTIzLjE5NS4xMzgiIH0.nPmjjRtUEwBJ3bKsyeZP3CAljMOCxlN9__OdN6mqkVmGVhcSpGWG9Tbhl16n-_lbfYtS735PzY4DtzcDX2MDCg"},
        {"name": "sessionid", "value": "e480fd7ba4aebf141b500b40"},
        {"name": "app_impressions","value": "1174180@1_7_7_7000_150_1|255710@1_7_7_7000_150_1|1426210@1_7_7_7000_150_1|1172470@1_7_7_7000_150_1|812140@1_7_7_7000_150_1|1293830@1_7_7_7000_150_1|1091500@1_7_7_7000_150_1|578080@1_7_7_7000_150_1|730@1_7_7_7000_150_1"}
        # 添加你的其他 cookies
    ]

    for cookie in cookies:
        driver.add_cookie(cookie)

    # 刷新页面
    driver.refresh()

    # 模拟滚动页面并爬取数据
    scroll_pause_time = 1
    screen_height = driver.execute_script("return window.screen.height;")
    i = 1
    data_rows = []

    while len(data_rows) < 100:
        # 滚动页面
        driver.execute_script(f"window.scrollTo(0, {screen_height} * {i});")
        i += 1
        time.sleep(scroll_pause_time)

        # 等待页面元素加载完成
        WebDriverWait(driver, 30).until(
            EC.presence_of_element_located((By.XPATH, '//*[@id="page_root"]/div[3]/div/div/div/div[3]/table/tbody/tr[1]'))
        )

        # 解析页面数据
        content = driver.page_source
        element = etree.HTML(content)

        for k in range(1, 101):  # 每次爬取 100 行
            ranking = element.xpath(f'//*[@id="page_root"]/div[3]/div/div/div/div[3]/table/tbody/tr[{k}]/td[2]/text()')
            name = element.xpath(f'//*[@id="page_root"]/div[3]/div/div/div/div[3]/table/tbody/tr[{k}]/td[3]/a/div/text()')
            now = element.xpath(f'//*[@id="page_root"]/div[3]/div/div/div/div[3]/table/tbody/tr[{k}]/td[5]/text()')
            today = element.xpath(f'//*[@id="page_root"]/div[3]/div/div/div/div[3]/table/tbody/tr[{k}]/td[6]/text()')
            data_rows.append([*ranking, *name, *now, *today])

        if len(data_rows) >= 100:
            break

    # 创建 DataFrame
    df = pd.DataFrame(data_rows[:100], columns=['ranking', 'name', 'now_players', 'today_players'])
    df['crawl_time'] = datetime.now()

    # 保存到 MySQL
    df.to_sql('online', engine, if_exists='append', index=False)
    print(f"数据已保存到 MySQL - {datetime.now()}")

# 每 15 分钟爬取一次
try:
    while True:
        crawl_and_save()
        time.sleep(15 * 60)  # 15 分钟
except KeyboardInterrupt:
    print("程序已终止")
finally:
    driver.quit()
