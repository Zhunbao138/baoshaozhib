from selenium import webdriver
from selenium.webdriver.chrome.service import Service
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
import pickle

# 配置ChromeDriver路径
chrome_service = Service('chromedriver.exe')  # 替换为你的ChromeDriver路径

# 创建浏览器实例
driver = webdriver.Chrome(service=chrome_service)

# 打开目标网址
url = 'https://data.stats.gov.cn/easyquery.htm?cn=E0103'
driver.get(url)

# 等待用户手动登录
input("请手动完成登录，然后按Enter继续...")

# 保存Cookies到文件
cookies = driver.get_cookies()
with open("cookies.pkl", "wb") as file:
    pickle.dump(cookies, file)

# 关闭浏览器
driver.quit()
