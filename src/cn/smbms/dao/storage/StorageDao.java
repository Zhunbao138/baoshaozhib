package cn.smbms.dao.storage;

import java.sql.Connection;
import java.util.List;
import cn.smbms.pojo.Storage; // 假设有一个Storage类用于封装存储相关的数据

public interface StorageDao {
    /**
     * 增加存储记录
     *
     * @param connection 数据库连接
     * @param storage 存储记录对象
     * @return 影响的行数
     * @throws Exception 抛出异常
     */
    public int add(Connection connection, Storage storage) throws Exception;

    /**
     * 通过查询条件获取存储列表
     *
     * @param connection 数据库连接
     * @return 存储记录列表
     * @throws Exception 抛出异常
     */
    public List<Storage> getStorageList(Connection connection, String productname) throws Exception;

    /**
     * 通过存储ID删除存储记录
     *
     * @param connection 数据库连接
     * @param delId 存储记录ID
     * @return 影响的行数
     * @throws Exception 抛出异常
     */
    public int deleteStorageById(Connection connection, String delId) throws Exception;

    /**
     * 通过存储ID获取存储记录
     *
     * @param connection 数据库连接
     * @param id 存储记录ID
     * @return 存储记录对象
     * @throws Exception 抛出异常
     */
    public Storage getStorageById(Connection connection, String id) throws Exception;

    /**
     * 修改存储记录信息
     *
     * @param connection 数据库连接
     * @param storage 存储记录对象
     * @return 影响的行数
     * @throws Exception 抛出异常
     */
    public int modify(Connection connection, Storage storage) throws Exception;
}