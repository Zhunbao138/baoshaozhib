from selenium import webdriver
from selenium.webdriver.chrome.service import Service
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
import pandas as pd

# 配置ChromeDriver路径
chrome_service = Service('chromedriver.exe')  # 替换为你的ChromeDriver路径

# 创建浏览器实例
driver = webdriver.Chrome(service=chrome_service)

# 打开目标网址
url = 'https://data.stats.gov.cn/easyquery.htm?cn=E0103'
driver.get(url)

#模拟用户点击，选择文件
#点击人口
WebDriverWait(driver, 2).until(
    EC.element_to_be_clickable((By.XPATH, '/html/body/div[5]/div[2]/div/div[1]/div/ul/li[1]/ul/li[3]/a/span[2]'))
).click()
#点击总人口
WebDriverWait(driver, 2).until(
    EC.element_to_be_clickable((By.XPATH, '/html/body/div[5]/div[2]/div/div[1]/div/ul/li[1]/ul/li[3]/ul/li[1]/a/span[2]'))
).click()
#点击选择城市
WebDriverWait(driver, 2).until(
    EC.element_to_be_clickable((By.XPATH, '/html/body/div[5]/div[2]/div/div[2]/div[1]/div/div[1]/div[2]/div[1]'))
).click()
#选择浙江省
WebDriverWait(driver, 2).until(
    EC.element_to_be_clickable((By.XPATH, '/html/body/div[5]/div[2]/div/div[2]/div[1]/div/div[1]/div[2]/div[2]/div[2]/ul/li[12]'))
).click()

# 等待表头和表格加载完成
WebDriverWait(driver, 2).until(
    EC.presence_of_element_located((By.XPATH, '/html/body/div[5]/div[2]/div/div[2]/div[2]/div[2]/div/div[1]/table/thead/tr/th[1]'))
)
WebDriverWait(driver, 2).until(
    EC.presence_of_element_located((By.XPATH, '/html/body/div[5]/div[2]/div/div[2]/div[2]/div[2]/div/div[4]/table/tbody/tr'))
)

# 获取表头元素列表
header_elements = driver.find_elements(By.XPATH, '/html/body/div[5]/div[2]/div/div[2]/div[2]/div[2]/div/div[1]/table/thead/tr/th')

# 提取所有表头文本
print("表头")
columns = []
for element in header_elements:
    print(element.get_attribute('innerText'))
    columns.append(element.get_attribute('innerText'))

# 获取表格元素
table = driver.find_element(By.XPATH, '/html/body/div[5]/div[2]/div/div[2]/div[2]/div[2]/div/div[4]/table')

# 初始化列表来存储表格数据
data = []

# 获取表格的所有行
rows = table.find_elements(By.XPATH, './/tbody/tr')

# 获取每行的单元格数据
for row in rows:
    cells = row.find_elements(By.XPATH, './/td')
    row_data = [cell.text for cell in cells]
    data.append(row_data)

# 关闭浏览器
driver.quit()

# 将数据转换为DataFrame
df = pd.DataFrame(data, columns=columns)

# 保存为CSV文件
df.to_csv('人口.csv', index=False,encoding='GBK')

print("表格数据已保存到人口.csv文件中")
