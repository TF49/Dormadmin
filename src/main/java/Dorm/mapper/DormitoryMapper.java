package Dorm.mapper;
/**
 * 宿舍管理Mapper代理类
 */

import Dorm.entity.Dormitory;
import java.util.List;

public interface DormitoryMapper
{
    //可用宿舍查询，即available字段大于0
    public List<Dormitory> availableList();

    //入住一个同学，减少一个床位
    public void subAvailable(Integer id);

    //退住一个同学，增加一个床位
    public void addAvailable(Integer id);

    //根据楼宇id查找该楼下的所有宿舍的id
    public List<Integer> findDormitoryIdByBuildingId(Integer buildingId);

    //查找一个可用宿舍
    public Integer findAvailableDormitoryId();

    //删除宿舍(删除楼宇时的关联删除，以及宿舍管理时的宿舍删除)
    public void delete(Integer id);

    //查询所有宿舍
    public List<Dormitory> list();

    //根据宿舍名查询
    public List<Dormitory> searchByName(String value);

    //根据宿舍电话查询
    public List<Dormitory> searchByTelephone(String value);

    //添加宿舍
    public void add(Dormitory dormitory);

    //修改宿舍
    public void update(Dormitory dormitory);

    //根据楼宇查询宿舍
    public List<Dormitory> findByBuildingId(Integer buildingId);
}
