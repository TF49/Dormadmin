package Dorm.service;

import Dorm.entity.Moveout;

import java.util.List;

public interface MoveoutService
{
    //查询迁出记录
    public List<Moveout> list();

    //搜索迁出记录
    public List<Moveout> search(String key, String value);
}
