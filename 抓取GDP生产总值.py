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

# 等待动态内容加载，具体的等待条件需要根据实际网页内容进行调整
WebDriverWait(driver, 10).until(
    EC.presence_of_element_located((By.XPATH, '/html/body/div[5]/div[2]/div/div[2]/div[2]/div[2]/div/div[4]/table'))
)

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
columns = ['地区', '2023', '2022', '2021', '2020', '2019', '2018', '2017', '2016', '2015', '2014']
df = pd.DataFrame(data, columns=columns)

# 保存为CSV文件
df.to_csv('GDP.csv', index=False,encoding='GBK')

print("表格数据已保存到GDP.csv文件中")
