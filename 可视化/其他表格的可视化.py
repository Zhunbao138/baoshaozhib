import pandas as pd
import matplotlib.pyplot as plt

plt.rcParams['font.sans-serif'] = ['SimHei']

# 读取 CSV 文件
file_path = "re_steam.csv"  # 替换为你的 CSV 文件路径
data = pd.read_csv(file_path)

# 统计评分占比
grade_counts = data['grade'].value_counts()
labels = grade_counts.index  # 获取评分标签
sizes = grade_counts.values  # 获取每个评分的数量

# 设置颜色和美观样式
colors = plt.cm.tab10.colors[:len(labels)]  # 使用 Matplotlib 内置调色板
explode = [0.1 if i == max(sizes) else 0 for i in sizes]  # 突出显示占比最大的部分

# 绘制饼图
plt.figure(figsize=(14, 12))
wedges, texts, autotexts = plt.pie(
    sizes,
    autopct='%1.1f%%',  # 显示百分比
    startangle=140,  # 起始角度
    colors=colors,  # 设置颜色
    explode=explode,  # 突出显示
    # 添加阴影
    textprops={'fontsize': 12},  # 调整文字大小
    pctdistance=0.85  # 调整百分比位置
)

# 添加图例（替代标签，避免重叠）
plt.legend(
    wedges, labels,
    title="评分",
    loc="center left",
    bbox_to_anchor=(1, 0, 0.5, 1),
    fontsize=12
)
# 添加标题
plt.title("各评分占比", fontsize=16)
plt.show()

# # 保存饼图
# output_image = "grade_pie_chart.png"
# plt.savefig(output_image, dpi=300)
# plt.show()
# print("饼图已保存到:", output_image)


# 发布年份统计数量

# 读取 CSV 文件
file_path = "可视化/steamGameData.xlsx"  # 替换为你的 CSV 文件路径
data = pd.read_csv(file_path)

# 确保 'date' 列已经是日期类型
data['date'] = pd.to_datetime(data['date'], errors='coerce')

# 提取年份并创建新列 'year'
data['year'] = data['date'].dt.year

# 统计每个年份的数量
year_counts = data['year'].value_counts().sort_index()  # 按年份排序

# 绘制柱状图
plt.figure(figsize=(10, 6))
plt.bar(year_counts.index, year_counts.values, color='skyblue')

# 设置标题和标签
plt.title("按发布年份统计的数量", fontsize=16)
plt.xlabel("发布年份", fontsize=12)
plt.ylabel("数量", fontsize=12)

# 显示年份的数值
for i, value in enumerate(year_counts.values):
    plt.text(year_counts.index[i], value + 4, str(value), ha='center', fontsize=10)

# 保存柱状图
# output_image = "yearly_release_bar_chart.png"
# plt.savefig(output_image, dpi=300)
plt.show()
