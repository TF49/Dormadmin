package Dorm.mapper;

import Dorm.entity.Moveout;

import java.util.List;

public interface MoveoutMapper
{
    //所有已迁出的学生
    public List<Moveout> list();

    //根据学生姓名查询已迁出的学生
    public List<Moveout> searchByStudentName(String value);

    //根据寝室名称查询已迁出的学生
    public List<Moveout> searchByDormitoryName(String value);
}
