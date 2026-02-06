package Dorm.service.impl;
/**
 * AbsentService接口的实现类
 */

import Dorm.entity.Absent;
import Dorm.mapper.AbsentMapper;
import Dorm.service.AbsentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AbsentServiceImpl implements AbsentService
{

    @Autowired
    private AbsentMapper absentMapper;

    @Override
    //查询所有缺勤记录
    public List<Absent> list()
    {
        return absentMapper.list();
    }

    @Override
    //搜索缺勤
    public List<Absent> search(String key, String value)
    {
        if(value.equals("")) return absentMapper.list();
        List<Absent> list = null;
        switch (key)
        {
            //根据楼宇名称搜索
            case "buildingName":
                list = absentMapper.searchByBuildingName(value);
                break;
            //根据宿舍名称搜索
            case "dormitoryName":
                list = absentMapper.searchByDormitoryName(value);
                break;
        }
        return list;
    }

    @Override
    //缺勤登记
    public void save(Absent absent)
    {
        absentMapper.save(absent);
    }
}