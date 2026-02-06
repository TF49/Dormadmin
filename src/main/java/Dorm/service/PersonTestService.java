package Dorm.service;

import Dorm.entity.PersonTest;
import java.util.List;

//一个Service接口不放@Service注解，而应放其实现类上
public interface PersonTestService
{
    List<PersonTest> selectAll();

    // 新增用户
    void addPerson(PersonTest person);

    // 删除用户
    void deletePerson(int id);

    // 重新排序所有用户ID
    void reorderPersonIds();
}