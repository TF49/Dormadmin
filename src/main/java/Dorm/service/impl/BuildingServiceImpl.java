package Dorm.service.impl;

import Dorm.entity.Building;
import Dorm.mapper.BuildingMapper;
import Dorm.mapper.DormitoryMapper;
import Dorm.mapper.StudentMapper;
import Dorm.service.BuildingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuildingServiceImpl implements BuildingService
{
    @Autowired
    private BuildingMapper buildingMapper;

    @Autowired
    private DormitoryMapper dormitoryMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    //查询
    public List<Building> list()
    {
        return buildingMapper.list();
    }

    @Override
    public List<Building> search(String key, String value)
    {
        if (value.equals("")) return buildingMapper.list();
        List<Building> list = null;
        switch (key)
        {
            case "name":
                list = buildingMapper.searchByName(value);
                break;
            case "introduction":
                list = buildingMapper.searchByIntroduction(value);
                break;
        }
        return list;
    }

    @Override
    /*添加
    *    在spring框架中，运行时异常可以触发事务回滚，且Service层仅负责业务逻辑，
    *    无需处理具体的异常，应该由调用者Controller进行处理
    *    所以此处不推荐使用异常捕捉
    * */
    public void add(Building building)
    {
        try
        {
            buildingMapper.add(building);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Override
    //修改
    public void update(Building building)
    {
        buildingMapper.update(building);
    }

    @Override
    public void delete(Integer id)
    {
        /*找到楼宇包含的所有宿舍
          找到宿舍包含的所有学生
          将学生的宿舍id更换为一个床位数大于0的宿舍id
          将该宿舍的可用床位数减少1
          删除宿舍，删除楼宇*/
        //根据楼宇id查找该楼的所有宿舍id
        List<Integer> dormitoryIdList = dormitoryMapper.findDormitoryIdByBuildingId(id);
        for (Integer dormitoryId : dormitoryIdList)
        {
            //每循环一次，就根据宿舍id查找该宿舍的所有学生id
            List<Integer> studentIdList = studentMapper.findStudentIdByDormitoryId(dormitoryId);
            for (Integer studentId : studentIdList)
            {
                //查找一个可用的宿舍id
                Integer availableDormitoryId = dormitoryMapper.findAvailableDormitoryId();
                //将学生的寝室id更换为可用的宿舍id
                studentMapper.resetDormitoryId(studentId, availableDormitoryId);
                //将新加入学生后的宿舍可用床位减少1
                dormitoryMapper.subAvailable(availableDormitoryId);
            }
            //删除宿舍
            dormitoryMapper.delete(dormitoryId);
        }
        //删除楼宇
        buildingMapper.delete(id);
    }
}
