package cn.smbms.pojo;

import java.math.BigDecimal;
import java.util.Date;

public class Vip {
    private Integer id;         // VIP ID
    private String name;        // VIP 名称
    private String phone;       // 手机号码
    private BigDecimal balance; // 余额
    private Integer points;     // 积分
    private Date birthday;      // 生日

    // Getters and Setters for id
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Getters and Setters for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getters and Setters for phone
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Getters and Setters for balance
    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    // Getters and Setters for points
    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }

    // Getters and Setters for birthday
    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }
}
