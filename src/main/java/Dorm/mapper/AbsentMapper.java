package Dorm.mapper;
/**
 * 学生缺勤mapper接口
 */

import Dorm.entity.Absent;
import java.util.List;

public interface AbsentMapper
{
    //查询缺勤记录
    public List<Absent> list();
    //根据楼宇名称查询缺勤记录
    public List<Absent> searchByBuildingName(String value);
    //根据宿管姓名查询缺勤记录
    public List<Absent> searchByDormitoryName(String value);
    //缺勤登记
    public void save(Absent absent);
}