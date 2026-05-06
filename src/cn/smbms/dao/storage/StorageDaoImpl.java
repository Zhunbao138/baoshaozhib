package cn.smbms.dao.storage;

import cn.smbms.dao.BaseDao;
import cn.smbms.pojo.Storage;
import com.mysql.jdbc.StringUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StorageDaoImpl  implements StorageDao{

    public int add(Connection connection, Storage storage) throws Exception{
        PreparedStatement pstm = null;
        int flag = 0;
        if(null != connection) {
            String sql = "INSERT INTO smbms_storage (id, productname, number, unit, totalmoney, createTime) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            Object[] params ={storage.getId(),storage.getProductname(),storage.getNumber(),storage.getUnit(),storage.getTotalmoney(),storage.getCreateTime()};
            flag = BaseDao.execute(connection, pstm, sql, params);
            // 关闭资源
            BaseDao.closeResource(null, pstm, null);
            // 打印日志信息
            System.out.println("dao--------flag " + flag);
        }
        return flag;
    }
    @Override
    public List<Storage> getStorageList(Connection connection, String productname) throws Exception {
        List<Storage> storageList = new ArrayList<>();
        PreparedStatement pstm = null;
        ResultSet rs = null;

        if (connection != null) {
            try {
                // 1. 重置 smbms_storage 表
                // 清空 smbms_storage 表
                String clearStorageSql = "TRUNCATE TABLE smbms_storage";
                pstm = connection.prepareStatement(clearStorageSql);
                pstm.executeUpdate();

                // 从 smbms_bill 表读取数据并插入 smbms_storage 表
                String updateStorageSql =
                        "INSERT INTO smbms_storage (productname, unit, number, totalmoney) " +
                                "SELECT productName, productUnit, SUM(productCount) AS totalCount, SUM(totalPrice) AS totalMoney " +
                                "FROM smbms_bill " +
                                "GROUP BY productName, productUnit";
                pstm = connection.prepareStatement(updateStorageSql);
                pstm.executeUpdate();

                // 2. 查询 smbms_storage 表
                StringBuffer sql = new StringBuffer("SELECT * FROM smbms_storage WHERE 1=1");
                if (!StringUtils.isNullOrEmpty(productname)) {
                    sql.append(" AND productname LIKE ?");
                    pstm = connection.prepareStatement(sql.toString());
                    pstm.setString(1, "%" + productname + "%");
                } else {
                    pstm = connection.prepareStatement(sql.toString());
                }

                rs = pstm.executeQuery();
                while (rs.next()) {
                    Storage _storage = new Storage();
                    _storage.setId(rs.getInt("id"));
                    _storage.setProductname(rs.getString("productname"));
                    _storage.setNumber(rs.getInt("number"));
                    _storage.setUnit(rs.getString("unit"));
                    _storage.setTotalmoney(rs.getBigDecimal("totalmoney"));
                    _storage.setCreateTime(rs.getTimestamp("createTime"));
                    storageList.add(_storage);
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            } finally {
                BaseDao.closeResource(null, pstm, rs);
            }
        }
        return storageList;
    }

    public int deleteStorageById(Connection connection,String delId) throws Exception{
        PreparedStatement pstm=null;
        int flag=0;
        if (null!=connection){
            String sql="delete from smbms_storage where id=?";
            Object[] params = {delId};
            flag = BaseDao.execute(connection, pstm, sql, params);
            BaseDao.closeResource(null, pstm, null);
        }
        return flag;
    }
    public  Storage getStorageById(Connection connection,String id) throws Exception{
        Storage storage=null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        if(null != connection){
            String sql = "select * from smbms_storage where id=?";
            Object[] params = {id};
            rs = BaseDao.execute(connection, pstm, rs, sql, params);
            if (rs.next()){
                storage=new Storage();
                storage.setId(rs.getInt("id"));
                storage.setProductname(rs.getString("productname"));
                storage.setNumber(rs.getInt("number"));
                storage.setUnit(rs.getString("unit"));
                storage.setTotalmoney(rs.getBigDecimal("totalmoney"));
                storage.setCreateTime(rs.getTimestamp("createTime"));
            }
            BaseDao.closeResource(null, pstm, rs);
        }
        return storage;
    }
    public int modify(Connection connection, Storage storage) throws Exception {
        int flag = 0;
        PreparedStatement pstm = null;
        if (null != connection) {
            // SQL 语句包括更新 id 字段
            String sql = "UPDATE smbms_storage SET id=?, productname=?, number=?, unit=?, totalmoney=?, createTime=? WHERE id = ?";
            Object[] params = {
                    storage.getId(), // 更新的新 id 值
                    storage.getProductname(), // 商品名称
                    storage.getNumber(), // 商品数量
                    storage.getUnit(), // 商品单位
                    storage.getTotalmoney(), // 总金额
                    storage.getCreateTime(), // 创建时间
                    storage.getId() // 原始 id，用于定位要更新的记录
            };
            pstm = connection.prepareStatement(sql);
            // 设置参数
            for (int i = 0; i < params.length; i++) {
                pstm.setObject(i + 1, params[i]);
            }
            flag = pstm.executeUpdate(); // 执行更新
            pstm.close(); // 关闭 PreparedStatement
        }
        return flag;
    }
}
