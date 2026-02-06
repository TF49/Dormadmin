package Dorm.service;
/**
 * 宿舍管理员管理业务逻辑接口
 */

import Dorm.entity.DormitoryAdmin;
import java.util.List;

public interface DormitoryAdminService
{
    /**
     * 查询所有宿舍管理员信息
     * @return 包含所有宿舍管理员信息的列表
     */
    public List<DormitoryAdmin> list();
    
    /**
     * 根据指定字段搜索宿舍管理员
     * @param key 搜索字段，可选值："username"(用户名)、"name"(姓名)、"telephone"(电话)
     * @param value 搜索关键词
     * @return 符合条件的宿舍管理员列表
     */
    public List<DormitoryAdmin> search(String key, String value);
    
    /**
     * 添加新的宿舍管理员
     * @param dormitoryAdmin 要添加的宿舍管理员对象
     */
    public void add(DormitoryAdmin dormitoryAdmin);
    
    /**
     * 删除指定ID的宿舍管理员
     * @param id 要删除的宿舍管理员ID
     */
    public void delete(Integer id);
    
    /**
     * 更新宿舍管理员信息
     * @param dormitoryAdmin 包含更新信息的宿舍管理员对象
     */
    public void update(DormitoryAdmin dormitoryAdmin);
}