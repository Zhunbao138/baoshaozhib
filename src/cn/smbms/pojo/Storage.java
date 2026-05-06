package cn.smbms.pojo;

import java.math.BigDecimal;
import java.util.Date;

public class Storage {
    private Integer id; // 存储ID
    private String productname; // 产品名称
    private Integer number; // 数量
    private String unit; // 单位
    private BigDecimal totalmoney; // 总金额
    private Date createTime; // 创建时间

    // Getters and Setters for id
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Getters and Setters for productname
    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    // Getters and Setters for number
    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    // Getters and Setters for unit
    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    // Getters and Setters for totalmoney
    public BigDecimal getTotalmoney() {
        return totalmoney;
    }

    public void setTotalmoney(BigDecimal totalmoney) {
        this.totalmoney = totalmoney;
    }

    // Getters and Setters for createTime
    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}