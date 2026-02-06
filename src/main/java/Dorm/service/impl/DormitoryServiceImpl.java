package Dorm.service.impl;
/**
 * 宿舍管理业务逻辑接口实现类
 */

import Dorm.mapper.DormitoryMapper;
import Dorm.mapper.StudentMapper;
import Dorm.service.DormitoryService;
import Dorm.entity.Dormitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DormitoryServiceImpl implements DormitoryService
{
    @Autowired
    private DormitoryMapper dormitoryMapper;

    @Autowired
    private StudentMapper studentMapper;
    @Override
    public List<Dormitory> availableList()
    {
        return dormitoryMapper.availableList();
    }

    @Override
    //查询所有宿舍
    public List<Dormitory> list()
    {
        return dormitoryMapper.list();
    }

    @Override
    //搜索宿舍
    public List<Dormitory> search(String key, String value)
    {
        if (value.equals("")) return dormitoryMapper.list();
        List<Dormitory> list = null;
        switch (key)
        {
            case "name":
                list = dormitoryMapper.searchByName(value);
                break;
            case "telephone":
                list = dormitoryMapper.searchByTelephone(value);
                break;
        }
        return list;
    }

    @Override
    //添加宿舍
    public void add(Dormitory dormitory)
    {
        dormitoryMapper.add(dormitory);
    }

    @Override
    //修改宿舍
    public void update(Dormitory dormitory)
    {
        dormitoryMapper.update(dormitory);
    }

    @Override
    /*
    删除宿舍(不与楼宇删除时关联)
     */
    public void delete(Integer id)
    {
        //根据待删除宿舍id查找该宿舍的所有学生id
        List<Integer> studentIdList = studentMapper.findStudentIdByDormitoryId(id);
        for (Integer studentId : studentIdList)
        {
            //查询可用床位的宿舍id，一间即可
            Integer availableDormitoryId = dormitoryMapper.findAvailableDormitoryId();
            //更改学生宿舍id为可用床位的宿舍id
            studentMapper.resetDormitoryId(studentId, availableDormitoryId);
            //对应宿舍可用床位数减少1
            dormitoryMapper.subAvailable(availableDormitoryId);
        }
        //删除宿舍
        dormitoryMapper.delete(id);
    }

    @Override
//根据楼宇id查询宿舍
    public List<Dormitory> findByBuildingId(Integer buildingId)
    {
        return dormitoryMapper.findByBuildingId(buildingId);
    }
}