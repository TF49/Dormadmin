package Dorm.service.impl;

import Dorm.entity.PersonTest;
import Dorm.mapper.PersonTestMapper;
import Dorm.service.PersonTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service注解应放在接口的实现类上
@Service
public class PersonTestServiceImpl implements PersonTestService {
    @Autowired
    private PersonTestMapper personTestMapper;

    @Override
    public List<PersonTest> selectAll()
    {
        return personTestMapper.selectAll();
    }

    @Override
    public void addPerson(PersonTest person)
    {
        personTestMapper.insert(person);
    }

    @Override
    public void deletePerson(int id)
    {
        // 1. 删除指定ID的用户
        personTestMapper.deleteById(id);

        // 2. 重新排序所有用户ID
        reorderPersonIds();
    }

    @Override
    public void reorderPersonIds()
    {
        // 获取所有用户（按ID排序）
        List<PersonTest> persons = personTestMapper.selectAll();

        // 如果没有用户，直接返回
        if (persons.isEmpty())
        {
            return;
        }

        // 依次更新每个用户的ID
        for (int i = 0; i < persons.size(); i++)
        {
            int newId = i + 1;
            PersonTest person = persons.get(i);

            // 如果当前用户的ID不等于应有的ID，则更新
            if (person.getId() != newId)
            {
                personTestMapper.updateId(person.getId(), newId);
            }
        }
    }
}