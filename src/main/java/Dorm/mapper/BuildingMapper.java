package Dorm.mapper;

import Dorm.entity.Building;
import java.util.List;

public interface BuildingMapper
{
    //默认显示列表
    public List<Building> list();
    //根据楼宇名称查询
    public List<Building> searchByName(String value);
    public List<Building> searchByIntroduction(String value);
    public void add(Building building);
    public void update(Building building);
    //删除楼宇
    public void delete(Integer id);
}
