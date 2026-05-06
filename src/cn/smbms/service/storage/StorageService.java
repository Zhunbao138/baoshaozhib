package cn.smbms.service.storage;

import cn.smbms.pojo.Provider;
import cn.smbms.pojo.Storage;

import java.util.List;

public interface StorageService {
    /**
     * 增加供应商
     * @param storage
     * @return
     */
    public boolean add(Storage storage);

    /**
     * 通过供应商名称、编码获取供应商列表-模糊查询-providerList
     * @param productname
     * @return
     */
    public List<Storage> getStorageList(String productname);

    /**
     * 通过proId删除Provider
     * @param delId
     * @return
     */
    public boolean deleteStorageById(String delId);

    /**
     *
     * @param id
     * @return
     */
    public Storage getStorageById(String id);

    /**
     * 修改用户信息
     * @param storage
     * @return
     */
    public boolean modify(Storage storage);
}
