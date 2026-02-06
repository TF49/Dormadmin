package Dorm.service;
/**
 * 宿舍管理业务逻辑接口
 */

import Dorm.entity.Dormitory;
import java.util.List;
public interface DormitoryService
{
    //查询床位可用宿舍
    public List<Dormitory> availableList();

    //查询所有宿舍
    public List<Dormitory> list();

    //搜索宿舍
    public List<Dormitory> search(String key, String value);

    //添加宿舍
    public void add(Dormitory dormitory);

    //修改宿舍
    public void update(Dormitory dormitory);

    //删除宿舍
    public void delete(Integer id);

    //根据楼宇查询宿舍
    public List<Dormitory> findByBuildingId(Integer buildingId);
}
