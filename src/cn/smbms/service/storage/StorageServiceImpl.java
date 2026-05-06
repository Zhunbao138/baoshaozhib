package cn.smbms.service.storage;

import cn.smbms.dao.BaseDao;
import cn.smbms.dao.storage.StorageDao;
import cn.smbms.dao.storage.StorageDaoImpl;
import cn.smbms.pojo.Storage;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class StorageServiceImpl implements StorageService {
    private StorageDao storageDao = new StorageDaoImpl(); // 注入StorageDao的实现类

    @Override
    public boolean add(Storage storage) {
        boolean flag = false;
        Connection connection = null;
        try {
            connection = BaseDao.getConnection();
            connection.setAutoCommit(false); // 开启JDBC事务管理
            if (storageDao.add(connection, storage) > 0) {
                connection.commit(); // 提交事务
                flag = true;
            } else {
                throw new Exception("Add operation failed, no rows affected.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            try {
                System.out.println("rollback==================");
                if (connection != null) {
                    connection.rollback(); // 回滚事务
                }
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        } finally {
            // 在service层进行connection连接的关闭
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
        return flag;
    }

    @Override
    public List<Storage> getStorageList(String productname) {
        Connection connection = null;
        List<Storage> storageList = null;
        try {
            connection = BaseDao.getConnection();
            storageList = storageDao.getStorageList(connection, productname);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
        return storageList;
    }

    @Override
    public boolean deleteStorageById(String delId) {
        Connection connection = null;
        try {
            connection = BaseDao.getConnection();
            int rowsAffected = storageDao.deleteStorageById(connection, delId);
            // 如果至少有一行被删除，则认为删除成功
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            // 发生异常时，认为删除失败
            return false;
        } finally {
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
    }

    @Override
    public Storage getStorageById(String id) {
        Connection connection = null;
        Storage storage = null;
        try {
            connection = BaseDao.getConnection();
            storage = storageDao.getStorageById(connection, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
        return storage;
    }

    @Override
    public boolean modify(Storage storage) {
        boolean flag = false;
        Connection connection = null;
        try {
            connection = BaseDao.getConnection();
            connection.setAutoCommit(false); // 开启JDBC事务管理
            if (storageDao.modify(connection, storage) > 0) {
                connection.commit(); // 提交事务
                flag = true;
            } else {
                throw new Exception("Modify operation failed, no rows affected.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            try {
                System.out.println("rollback==================");
                if (connection != null) {
                    connection.rollback(); // 回滚事务
                }
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
        } finally {
            // 在service层进行connection连接的关闭
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
        return flag;
    }
}