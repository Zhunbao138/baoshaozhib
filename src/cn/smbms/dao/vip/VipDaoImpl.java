package cn.smbms.dao.vip;

import cn.smbms.dao.BaseDao;
import cn.smbms.pojo.Vip;
import com.mysql.jdbc.StringUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VipDaoImpl implements VipDao {

    @Override
    public int add(Connection connection, Vip vip) throws Exception {
        PreparedStatement pstm = null;
        int flag = 0;
        if (connection != null) {
            String sql = "INSERT INTO smbms_vip (id, name, phone, balance, points, birthday) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            Object[] params = {
                    vip.getId(), vip.getName(), vip.getPhone(), vip.getBalance(), vip.getPoints(), vip.getBirthday()
            };
            flag = BaseDao.execute(connection, pstm, sql, params);
            BaseDao.closeResource(null, pstm, null);
            System.out.println("dao--------flag " + flag);
        }
        return flag;
    }

    @Override
    public List<Vip> getVipList(Connection connection, String name) throws Exception {
        List<Vip> vipList = new ArrayList<>();
        PreparedStatement pstm = null;
        ResultSet rs = null;
        if (connection != null) {
            StringBuffer sql = new StringBuffer("SELECT * FROM smbms_vip WHERE 1=1");
            try {
                if (!StringUtils.isNullOrEmpty(name)) {
                    sql.append(" AND name LIKE ?");
                    pstm = connection.prepareStatement(sql.toString());
                    pstm.setString(1, "%" + name + "%");
                } else {
                    pstm = connection.prepareStatement(sql.toString());
                }
                rs = pstm.executeQuery();
                while (rs.next()) {
                    Vip vip = new Vip();
                    vip.setId(rs.getInt("id"));
                    vip.setName(rs.getString("name"));
                    vip.setPhone(rs.getString("phone"));
                    vip.setBalance(rs.getBigDecimal("balance"));
                    vip.setPoints(rs.getInt("points"));
                    vip.setBirthday(rs.getDate("birthday"));
                    vipList.add(vip);
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            } finally {
                BaseDao.closeResource(null, pstm, rs);
            }
        }
        return vipList;
    }

    @Override
    public int deleteVipById(Connection connection, String vipId) throws Exception {
        PreparedStatement pstm = null;
        int flag = 0;
        if (connection != null) {
            String sql = "DELETE FROM smbms_vip WHERE id=?";
            Object[] params = {vipId};
            flag = BaseDao.execute(connection, pstm, sql, params);
            BaseDao.closeResource(null, pstm, null);
        }
        return flag;
    }

    @Override
    public Vip getVipById(Connection connection, String vipId) throws Exception {
        Vip vip = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        if (connection != null) {
            String sql = "SELECT * FROM smbms_vip WHERE id=?";
            Object[] params = {vipId};
            rs = BaseDao.execute(connection, pstm, rs, sql, params);
            if (rs.next()) {
                vip = new Vip();
                vip.setId(rs.getInt("id"));
                vip.setName(rs.getString("name"));
                vip.setPhone(rs.getString("phone"));
                vip.setBalance(rs.getBigDecimal("balance"));
                vip.setPoints(rs.getInt("points"));
                vip.setBirthday(rs.getDate("birthday"));
            }
            BaseDao.closeResource(null, pstm, rs);
        }
        return vip;
    }

    @Override
    public int modify(Connection connection, Vip vip) throws Exception {
        int flag = 0;
        PreparedStatement pstm = null;
        if (connection != null) {
            String sql = "UPDATE smbms_vip SET name=?, phone=?, balance=?, points=?, birthday=? WHERE id=?";
            Object[] params = {
                    vip.getName(), vip.getPhone(), vip.getBalance(), vip.getPoints(), vip.getBirthday(), vip.getId()
            };
            pstm = connection.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                pstm.setObject(i + 1, params[i]);
            }
            flag = pstm.executeUpdate();
            pstm.close();
        }
        return flag;
    }
}
