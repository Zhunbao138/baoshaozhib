# -*- coding: utf-8 -*-

import numpy as np
import matplotlib.pyplot as plt
from scipy.optimize import curve_fit
from matplotlib import rcParams

# 配置 Matplotlib 以支持中文显示
rcParams['font.sans-serif'] = ['SimHei']  # 指定默认字体
rcParams['axes.unicode_minus'] = False    # 解决保存图像时负号 '-' 显示为方块的问题

# 数据
t = np.array([2012, 2013, 2014, 2015, 2016, 2017, 2018, 2019, 2020, 2021, 2022, 2023])
p = np.array([5685, 5784, 5890, 5958, 6072, 6170, 6273, 6375, 6468, 6540, 6577, 6627])

# 逻辑斯蒂模型函数
def logistic_model(t, xm, b, t0):
    return xm / (1 + np.exp(-b * (t - t0)))

# 初始参数猜测
initial_params = [7000, 0.07, 1997]

# 拟合
beta, cov = curve_fit(logistic_model, t, p, p0=initial_params)

# 打印估计的参数
print('估计的参数:')
print(f'xm: {beta[0]}')
print(f'b: {beta[1]}')
print(f't0: {beta[2]}')

# 预测未来人口
future_t = np.arange(2012, 2053)
predicted_p = logistic_model(future_t, *beta)

# 计算相对人口增长率
relative_growth_rate = np.diff(predicted_p) / predicted_p[:-1]

# 显示预测的相对人口增长率
print('预测的相对人口增长率:')
print(relative_growth_rate)

# 绘图
plt.figure(figsize=(10, 8))

# 人口数量的逻辑斯蒂模型预测
plt.subplot(2, 1, 1)
plt.plot(t, p, 'bo', label='实际人口', markerfacecolor='b')
plt.plot(future_t, predicted_p, 'r-', label='模型预测')
plt.xlabel('年份')
plt.ylabel('人口数量')
plt.title('人口数量的逻辑斯蒂模型预测')
plt.legend(loc='best')
plt.grid(True)

# 预测的相对人口增长率
plt.subplot(2, 1, 2)
plt.plot(future_t[:-1], relative_growth_rate, 'g-')
plt.xlabel('年份')
plt.ylabel('相对人口增长率')
plt.title('预测的相对人口增长率')
plt.grid(True)

plt.tight_layout()
plt.show()
