package cn.smbms.dao.vip;

import cn.smbms.pojo.Vip;

import java.sql.Connection;
import java.util.List;

public interface VipDao {

    /**
     * 增加VIP记录
     *
     * @param connection 数据库连接
     * @param vip VIP记录对象
     * @return 影响的行数
     * @throws Exception 抛出异常
     */
    int add(Connection connection, Vip vip) throws Exception;

    /**
     * 获取VIP列表
     *
     * @param connection 数据库连接
     * @param name VIP名称（可选）
     * @return VIP记录列表
     * @throws Exception 抛出异常
     */
    List<Vip> getVipList(Connection connection, String name) throws Exception;

    /**
     * 通过VIP ID删除VIP记录
     *
     * @param connection 数据库连接
     * @param vipId VIP ID
     * @return 影响的行数
     * @throws Exception 抛出异常
     */
    int deleteVipById(Connection connection, String vipId) throws Exception;

    /**
     * 通过VIP ID获取VIP记录
     *
     * @param connection 数据库连接
     * @param vipId VIP ID
     * @return VIP对象
     * @throws Exception 抛出异常
     */
    Vip getVipById(Connection connection, String vipId) throws Exception;

    /**
     * 修改VIP记录
     *
     * @param connection 数据库连接
     * @param vip VIP对象
     * @return 影响的行数
     * @throws Exception 抛出异常
     */
    int modify(Connection connection, Vip vip) throws Exception;
}
