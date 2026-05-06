package cn.smbms.service.vip;

import cn.smbms.dao.BaseDao;
import cn.smbms.dao.vip.VipDao;
import cn.smbms.dao.vip.VipDaoImpl;
import cn.smbms.pojo.Vip;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class VipServiceImpl implements VipService {
    private VipDao vipDao = new VipDaoImpl(); // 注入VipDao的实现类

    @Override
    public boolean add(Vip vip) {
        boolean flag = false;
        Connection connection = null;
        try {
            connection = BaseDao.getConnection();
            connection.setAutoCommit(false); // 开启JDBC事务管理
            if (vipDao.add(connection, vip) > 0) {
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
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
        return flag;
    }

    @Override
    public List<Vip> getVipList(String name) {
        Connection connection = null;
        List<Vip> vipList = null;
        try {
            connection = BaseDao.getConnection();
            vipList = vipDao.getVipList(connection, name);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
        return vipList;
    }

    @Override
    public boolean deleteVipById(String vipId) {
        Connection connection = null;
        try {
            connection = BaseDao.getConnection();
            int rowsAffected = vipDao.deleteVipById(connection, vipId);
            // 如果至少有一行被删除，则认为删除成功
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
    }

    @Override
    public Vip getVipById(String vipId) {
        Connection connection = null;
        Vip vip = null;
        try {
            connection = BaseDao.getConnection();
            vip = vipDao.getVipById(connection, vipId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
        return vip;
    }

    @Override
    public boolean modify(Vip vip) {
        boolean flag = false;
        Connection connection = null;
        try {
            connection = BaseDao.getConnection();
            connection.setAutoCommit(false); // 开启JDBC事务管理
            if (vipDao.modify(connection, vip) > 0) {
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
            if (connection != null) {
                BaseDao.closeResource(connection, null, null);
            }
        }
        return flag;
    }
}
