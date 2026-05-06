from pyecharts.charts import Map
from pyecharts import options as opts
import pandas as pd

data = pd.read_csv('data.csv',encoding='GBK')
# 设置下年份
year = '2023年'
# 选择data数据里，地区和设置年份的这2列
info = data[['地区', year]]
# 打印下选择好的这2列的前5行内容（默认）
print(info.head())

# 将DataFrame数据（info）转换为二维列表（List of Lists）的形式，
# 其中每个内部列表对应于DataFrame的一行数据
info_list = info.values.tolist()
# 打印看下数据结构
print(info_list)

# 创建一个map对象，用来生成地图
map = Map()

map.add(
    series_name='GDP生产总值',
    data_pair=info_list,
    maptype='china',
    zoom=1,
)

map.set_global_opts(
    title_opts=opts.TitleOpts(
        title=f'{year}GDP生产总值（元）',
        subtitle='数据来源：国家统计局',
        pos_right='center',
        pos_top='5%'
    ),
    visualmap_opts=opts.VisualMapOpts(
        max_=53617,
        min_=10990,
        range_color=['#1E9600', '#FFF200', '#FF0000']
    )
)

# 把设置好的地图渲染成一个html文件，可以用浏览器进行打开
map.render(f'{year}GDP生产总值.html')
