package Dorm.service.impl;

/**
 * 学生管理业务StudentService逻辑接口实现类
 */
import Dorm.entity.Student;
import Dorm.entity.Moveout;
import Dorm.mapper.StudentMapper;
import Dorm.mapper.DormitoryMapper;
import Dorm.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService
{
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private DormitoryMapper dormitoryMapper;

    @Override
    public List<Student> list()
    {
        return studentMapper.list();
    }

    //添加学生
    @Override
    public void add(Student student)
    {
        //获取系统时间
        Date date = new Date();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        student.setCreateDate(format.format(date));
        studentMapper.add(student);
        //添加一个学生，减少一个床位
        dormitoryMapper.subAvailable(student.getDormitoryId());
    }

    //修改学生
    @Override
    public void update(Student student)
    {
        studentMapper.update(student);
        //如果原寝室号不等于当前修改后的寝室号
        if (!student.getDormitoryId().equals(student.getOldDormitoryId()))
        {
            //将原寝室号可用床位增加，新寝室可用床位减少
            dormitoryMapper.subAvailable(student.getDormitoryId());
            dormitoryMapper.addAvailable(student.getOldDormitoryId());
        }
    }

    //删除学生
    @Override
    public void delete(Student student)
    {
        studentMapper.delete(student.getId());
        //删除学生后，将对应请示床位数增加
        dormitoryMapper.addAvailable(student.getDormitoryId());
    }

    //搜索学生
    @Override
    public List<Student> search(String key, String value)
    {
        //如果查询的关键字为空，则查询全部
        if (value.equals("")) return studentMapper.list();
        List<Student> list = null;
        switch (key)
        {
            //根据学号查询
            case "number":
                list = studentMapper.searchByNumber(value);
                break;
            //根据姓名查询
            case "name":
                list = studentMapper.searchByName(value);
                break;
        }
        return list;
    }

    @Override
    //查询状态为"入住"的学生
    public List<Student> moveoutList()
    {
        return studentMapper.moveoutList();
    }

    @Override
    //搜索学生
    public List<Student> searchForMoveoutList(String key, String value)
    {
        //如果没有任何关键字，直接点击“搜索”按钮则返回所有“入住”状态的学生记录
        if (value.equals("")) return studentMapper.moveoutList();
        List<Student> list = null;
        switch (key)
        {
            //根据学号查询
            case "number":
                list = studentMapper.searchForMoveoutByNumber(value);
                break;
            //根据姓名查询
            case "name":
                list = studentMapper.searchForMoveoutByName(value);
                break;
        }
        return list;
    }

    @Override
    //迁出学生
    public void moveout(Moveout moveout)
    {
        //将“迁出”学生的宿舍id，增加其床位数为1
        dormitoryMapper.addAvailable(moveout.getDormitoryId());
        //设置学生状态为“迁出”
        studentMapper.updateStateById(moveout.getStudentId());
        Date date = new Date();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        moveout.setCreateDate(format.format(date));
        //将已迁出学生写入moveout表
        studentMapper.moveout(moveout);
    }

    @Override
//根据宿舍id查询学生
    public List<Student> findByDormitoryId(Integer dormitoryId)
    {
        return studentMapper.findByDormitoryId(dormitoryId);
    }
}
