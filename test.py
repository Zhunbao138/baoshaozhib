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

# 加载Cookies
with open("cookies.pkl", "rb") as file:
    cookies = pickle.load(file)
    for cookie in cookies:
        driver.add_cookie(cookie)

# 刷新页面以应用Cookies
driver.refresh()

# 确认你已经登录
print("已加载Cookies并刷新页面")

# 继续你的爬虫操作...
# 例如，等待并点击下载按钮
download_button_xpath = '/html/body/div[5]/div[1]/div[1]/div[2]/ul[2]/li[1]/a'
WebDriverWait(driver, 10).until(
    EC.element_to_be_clickable((By.XPATH, download_button_xpath))
).click()

# 等待并选择CSV选项
csv_option_xpath = '/html/body/div[15]/div[2]/div/div[1]/input[2]'
WebDriverWait(driver, 10).until(
    EC.element_to_be_clickable((By.XPATH, csv_option_xpath))
).click()

# 等待并点击确认下载按钮
confirm_download_button_xpath = '/html/body/div[15]/div[2]/div/div[2]/div[1]'
WebDriverWait(driver, 10).until(
    EC.element_to_be_clickable((By.XPATH, confirm_download_button_xpath))
).click()

# 等待下载完成
import time
time.sleep(10)  # 可以根据文件大小和下载速度调整等待时间

# 关闭浏览器
driver.quit()

print("CSV文件已下载到指定目录中")
