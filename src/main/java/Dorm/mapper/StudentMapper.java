package Dorm.mapper;

/**
 * 学生管理Mapper代理类
 */

import Dorm.entity.Moveout;
import Dorm.entity.Student;
import java.util.List;

public interface StudentMapper
{
    public List<Student> list();

    //添加
    public void add(Student student);

    //修改
    public void update(Student student);

    //删除
    public void delete(Integer id);

    //根据学号查询
    public List<Student> searchByNumber(String value);

    //根据姓名查询
    public List<Student> searchByName(String value);

    //根据宿舍id查找所有学生id
    public List<Integer> findStudentIdByDormitoryId(Integer dormitoryId);

    //更换学生的宿舍
    public void resetDormitoryId(Integer studentId, Integer dormitoryId);

    //查询所有状态为“入住”的学生
    public List<Student> moveoutList();

    //根据学号查询状态为”入住“的学生
    public List<Student> searchForMoveoutByNumber(String value);

    //根据姓名查询状态为“入住”的学生
    public List<Student> searchForMoveoutByName(String value);

    //设置学生状态为“迁出”
    public void updateStateById(Integer id);

    //将已迁出学生写入moveout表
    public void moveout(Moveout moveout);

    //根据寝室查询学生
    public List<Student> findByDormitoryId(Integer dormitoryId);
}
