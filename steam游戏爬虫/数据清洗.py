import pandas as pd
import openpyxl
import re  # 正则表达式库
import collections  # 词频统计库
import numpy as np  # numpy数据处理库

# 读取 Excel 文件
input_path = "steam_w.xlsx"  # 替换为你的 Excel 文件路径
data = pd.read_excel(input_path)


# 将 date 列转换为标准日期格式
# 如果无法解析，将其设为 NaT，并提示检查
# 清理 date 列：去除前后多余的空格
data['date'] = data['date'].str.strip()
data['date'] = pd.to_datetime(data['date'], format='%d %b, %Y', errors='coerce')

# 检查是否有无法解析的日期
invalid_dates = data[data['date'].isna()]
if not invalid_dates.empty:
    print("以下行的日期格式无效，请检查：")
    print(invalid_dates)
# 创建英文到中文的映射字典
grade_translation = {
    "Overwhelmingly Positive": "好评如潮",
    "Very Positive": "特别好评",
    "Positive": "好评",
    "Mostly Positive": "大多好评",
    "Mixed": "褒贬不一",
    "Mostly Negative": "大多差评",
    "Negative": "差评",
    "Very Negative": "特别差评",
    "Overwhelmingly Negative": "差评如潮"
}

# 将 grade 列的英文评价翻译为中文
data['grade'] = data['grade'].replace(grade_translation)

# 处理 price 列
data['price'] = data['price'].replace('Free', '0')  # 将 "Free" 替换为 "0"
data['price'] = data['price'].str.replace(r'[¥,]', '', regex=True)  # 替换特殊符号为空
data['price'] = data['price'].astype(float)  # 转换为浮点数

# 保存处理后的数据到新的 CSV 文件
output_path = "re_steam_w.csv"
data.to_csv(output_path, index=False, encoding='utf-8-sig')  # 保存为 UTF-8 格式以支持多语言

print("数据处理完成，结果已保存到:", output_path)
