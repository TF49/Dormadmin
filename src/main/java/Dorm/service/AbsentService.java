package Dorm.service;
/**
 * 学生缺勤业务逻辑处理接口
 */

import Dorm.entity.Absent;
import java.util.List;

public interface AbsentService
{
    //查询缺勤
    public List<Absent> list();
    //搜索缺勤
    public List<Absent> search(String key,String value);
    //添加缺勤
    public void save(Absent absent);
}