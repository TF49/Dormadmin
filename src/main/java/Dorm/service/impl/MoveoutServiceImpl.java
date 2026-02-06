package Dorm.service.impl;

import Dorm.entity.Moveout;
import Dorm.mapper.MoveoutMapper;
import Dorm.service.MoveoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MoveoutServiceImpl implements MoveoutService
{
    @Autowired
    private MoveoutMapper moveoutMapper;

    @Override
    //查询迁出
    public List<Moveout> list()
    {
        return moveoutMapper.list();
    }

    @Override
    //搜索迁出
    public List<Moveout> search(String key, String value)
    {
        //如果查询的关键字为空，则返回所有迁出记录
        if (value.equals("")) return moveoutMapper.list();
        List<Moveout> list = null;
        switch (key)
        {
            //根据姓名查询
            case "studentName":
                list = moveoutMapper.searchByStudentName(value);
                break;
            //根据宿舍名称查询
            case "dormitoryName":
                list = moveoutMapper.searchByDormitoryName(value);
        }
        return list;
    }
}
