import dash
from dash import dcc, html
import plotly.express as px
import pandas as pd
import dash_bootstrap_components as dbc
from dash.dependencies import Input, Output, State
import matplotlib.pyplot as plt
import numpy as np

# 创建 Dash 应用
app = dash.Dash(__name__, external_stylesheets=[dbc.themes.BOOTSTRAP])

# 读取数据
file_path = "out(spark结果输出)/part-00000-a2fe8bcf-1b10-4453-945d-8b67c5a97ed5-c000.csv"  # 替换为你的 CSV 文件路径
data = pd.read_csv(file_path)

# 获取时间列
time_columns = [col for col in data.columns if col.startswith("time_")]
time_mapping = {col: f"{int(float(col.split('_')[1]))}:{'30' if '.5' in col else '00'}" for col in time_columns}

# 修改列名为可读的时间格式
data = data.rename(columns=time_mapping)
new_time_columns = [time_mapping[col] for col in time_columns]  # 更新列名映射

# 计算每个游戏的平均数值并排序，获取前 20 名
data['average'] = data[new_time_columns].mean(axis=1)
top_20_games = data.sort_values(by='average', ascending=False).head(20)

# 将数据从宽格式转换为长格式
melted_data = top_20_games.melt(
    id_vars=["game"],  # 保留的标识列
    value_vars=new_time_columns,  # 要转换的列
    var_name="time",  # 新的列名：时间点
    value_name="value"  # 新的列名：数值
)

# 创建初始图表
fig = px.line(
    melted_data[melted_data['game'].isin(top_20_games['game'][:5])],  # 默认显示前 5 个游戏
    x="time",
    y="value",
    color="game",
    labels={"time": "时间点", "value": "数值", "game": "游戏名称"},
    title="前5个游戏的时间数据折线图",
    markers=True,
)

# 游戏类型的柱状图
def generate_game_type_bar_chart():
    # 输入和输出文件路径
    input_file = 'cleaned_game_data.csv'  # 你的 CSV 文件路径

    # 读取 CSV 文件
    df = pd.read_csv(input_file, encoding='utf-8-sig')

    # 获取游戏类型列（第二列）
    game_type_column = df.columns[1]  # 第二列
    game_types = df[game_type_column].dropna()

    # 分割逗号隔开的类型，统计每个类型的次数
    type_count = {}
    for types in game_types:
        for t in types.split(','):
            t = t.strip()  # 去除空格
            if t:  # 确保非空
                type_count[t] = type_count.get(t, 0) + 1

    # 将统计结果转为 DataFrame
    type_count_df = pd.DataFrame(list(type_count.items()), columns=['游戏类型', '数量'])

    # 计算总数和占比
    total_count = type_count_df['数量'].sum()
    type_count_df['占比'] = type_count_df['数量'] / total_count

    # 将占比低于2%的归为“其他”
    others = type_count_df[type_count_df['占比'] < 0.02]['数量'].sum()
    type_count_df = type_count_df[type_count_df['占比'] >= 0.02]
    if others > 0:
        others_df = pd.DataFrame([{'游戏类型': '其他', '数量': others}])
        type_count_df = pd.concat([type_count_df, others_df], ignore_index=True)

    # 按数量从低到高排序
    type_count_df = type_count_df.sort_values(by='数量', ascending=True)

    # 生成颜色渐变
    colors = plt.cm.viridis(np.linspace(0.2, 0.8, len(type_count_df)))

    # 绘制柱状图
    plt.figure(figsize=(12, 8))
    bars = plt.bar(type_count_df['游戏类型'], type_count_df['数量'], color=colors)

    # 在每个柱子上方添加占比标注
    for bar, percentage in zip(bars, type_count_df['占比']):
        height = bar.get_height()
        plt.text(bar.get_x() + bar.get_width() / 2, height, f'{percentage:.1%}',
                 ha='center', va='bottom', fontsize=10, color='black')

    # 设置图表标题和坐标轴标签
    plt.xlabel('游戏类型', fontsize=12)
    plt.ylabel('数量', fontsize=12)
    plt.title('游戏类型数量统计', fontsize=16)
    plt.xticks(rotation=45)  # 横轴标签旋转45度

    # 调整布局
    plt.tight_layout()

    # 保存柱状图为图片
    plt.savefig('game_type_bar_chart_sorted.png', dpi=300)

# 生成柱状图
generate_game_type_bar_chart()

# 布局设计
app.layout = html.Div([
    dbc.Row([
        dbc.Col(
            html.H1("前20个游戏的时间数据",
                    style={'text-align': 'center', 'margin-bottom': '10px'}),
            width=12
        )
    ], style={'margin-bottom': '10px'}),
    dbc.Row([
        dbc.Col([
            html.Label("选择显示的游戏:", style={'font-weight': 'bold', 'margin-bottom': '10px'}),
            html.Div([
                html.Button("全选", id="select_all", n_clicks=0, style={'margin-right': '10px'}),
                html.Button("全不选", id="deselect_all", n_clicks=0)
            ], style={'margin-bottom': '10px'}),
            html.Div(
                dcc.Checklist(
                    id='game_selector',
                    options=[{'label': game, 'value': game} for game in top_20_games['game']],
                    value=top_20_games['game'].tolist()[:5],
                    style={
                        'display': 'flex',
                        'flexDirection': 'column',
                        'height': '600px',
                        'overflowY': 'auto',
                        'padding': '10px',
                        'border': '1px solid #ddd',
                        'border-radius': '5px',
                        'background-color': '#f9f9f9'
                    }
                ),
                style={'max-height': '650px', 'overflow': 'hidden'}
            ),
        ], width=2, style={'padding-right': '15px'}),
        dbc.Col([
            dcc.Graph(
                id='line_chart',
                figure=fig,
                style={
                    'height': '85vh',
                    'border': '1px solid #ddd',
                    'border-radius': '5px',
                    'padding': '10px',
                    'background-color': '#f9f9f9'
                }
            ),
            html.Div(
                html.Img(src='/assets/game_type_bar_chart_sorted.png', style={'width': '100%', 'height': 'auto'})
            )
        ], width=10, style={'padding-left': '15px'}),
    ], style={'padding': '20px'})
])


# 回调函数：更新图表
@app.callback(
    Output('line_chart', 'figure'),
    Input('game_selector', 'value')
)
def update_chart(selected_games):
    filtered_data = melted_data[melted_data['game'].isin(selected_games)]
    fig = px.line(
        filtered_data,
        x="time",
        y="value",
        color="game",
        labels={"time": "时间点", "value": "数值", "game": "游戏名称"},
        title="选择的游戏的时间数据折线图",
        markers=True,
        line_shape="spline",
    )
    fig.update_layout(
        title_font_size=20,
        xaxis_title_font_size=16,
        yaxis_title_font_size=16,
        legend_title_font_size=14,
        plot_bgcolor="#f9f9f9",
    )
    return fig


# 回调函数：全选和全不选
@app.callback(
    Output('game_selector', 'value'),
    [Input('select_all', 'n_clicks'), Input('deselect_all', 'n_clicks')],
    State('game_selector', 'options')
)
def toggle_select(select_all_clicks, deselect_all_clicks, options):
    ctx = dash.callback_context
    if not ctx.triggered:
        return dash.no_update
    button_id = ctx.triggered[0]['prop_id'].split('.')[0]
    if button_id == 'select_all':
        return [option['value'] for option in options]
    elif button_id == 'deselect_all':
        return []
    return dash.no_update


# 运行应用
if __name__ == '__main__':
    app.run_server(debug=True)
