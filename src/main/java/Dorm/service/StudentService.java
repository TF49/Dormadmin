package Dorm.service;
/**
 * 学生管理业务StudentService逻辑接口
 */
import Dorm.entity.Moveout;
import Dorm.entity.Student;
import java.util.List;
public interface StudentService
{
    public List<Student> list();

    //学生添加
    public void add(Student student);

    //学生修改
    public void update(Student student);

    //学生删除
    public void delete(Student student);

    //学生搜索
    public List<Student> search(String key, String value);

    //查询状态为“入住”的学生
    public List<Student> moveoutList();

    //搜索学生
    public List<Student> searchForMoveoutList(String key, String value);

    //迁出学生
    public void moveout(Moveout moveout);

    //根据宿舍id查询学生
    public List<Student> findByDormitoryId(Integer dormitoryId);
}
