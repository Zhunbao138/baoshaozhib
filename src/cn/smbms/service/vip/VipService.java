package cn.smbms.service.vip;

import cn.smbms.pojo.Vip;

import java.util.List;

public interface VipService {
    /**
     * 增加VIP记录
     * @param vip VIP对象
     * @return 是否成功
     */
    boolean add(Vip vip);

    /**
     * 通过VIP名称获取VIP列表（模糊查询）
     * @param name VIP名称
     * @return VIP列表
     */
    List<Vip> getVipList(String name);

    /**
     * 通过VIP ID删除VIP记录
     * @param vipId VIP ID
     * @return 是否成功
     */
    boolean deleteVipById(String vipId);

    /**
     * 通过VIP ID获取VIP记录
     * @param vipId VIP ID
     * @return VIP对象
     */
    Vip getVipById(String vipId);

    /**
     * 修改VIP记录
     * @param vip VIP对象
     * @return 是否成功
     */
    boolean modify(Vip vip);
}
