package Dorm.mapper;

import Dorm.entity.PersonTest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface PersonTestMapper
{
    /**
     * 由于查询的数据类型有多个，所以返回类型为List集合
     * Person是返回类型，需要与映射文件PersonMapper.xml中，mapper.PersonMapper名称空间下的resultType中的一致，即都是Person
     * selectAll为映射文件中的SQL语句id
     */
    public List<PersonTest> selectAll();

    //新增用户
    public void insert(PersonTest person);

    //根据ID删除用户
    public void deleteById(int id);

    // 更新单个用户ID
    public void updateId(@Param("oldId") int oldId, @Param("newId") int newId);

}