# -*- coding: utf-8 -*-
import numpy as np
import pandas as pd
import statsmodels.api as sm
from statsmodels.formula.api import ols

# 定义GDP和人口数据
GDP = np.array([1013,1165,1377,1792,2334,2920,3400,3870,4330,4690,5330,5890,6530,7490,8740,10123,11900,14340,16530,18590,28700,32300,34500,37900,41200,44200,48000,52300,58000,63600,64600,73500,77700,82600])
population = np.array([4238,4269.5,4304.4,4334.8,4363.7,4389,4413,4434.8,4456.2,4475.4,4679.9,4728.8,4776.4,4856.8,4925.2,4990.9,5071.8,5154.9,5212.4,5275.5,5446.5,5570,5685,5784,5890,5958,6072,6170,6273,6375,6468,6540,6577,6627])

# 计算GDP增长率
GDP_growth_rate = np.diff(GDP) / GDP[:-1] * 100

# 计算人口增长率
population_growth_rate = np.diff(population) / population[:-1] * 100

# 调整年份范围
years = np.arange(1991, 2024)

# 创建数据框
data = pd.DataFrame({
    'year': years,
    'GDP_growth_rate': GDP_growth_rate,
    'population_growth_rate': population_growth_rate
})

# 进行方差分析
model = ols('GDP_growth_rate ~ population_growth_rate', data=data).fit()
anova_table = sm.stats.anova_lm(model, typ=2)
print(anova_table)
