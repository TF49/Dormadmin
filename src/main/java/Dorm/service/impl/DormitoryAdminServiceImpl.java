package Dorm.service.impl;

/**
 * DormitoryAdminService的实现类
 */

import Dorm.entity.DormitoryAdmin;
import Dorm.mapper.DormitoryAdminMapper;
import Dorm.service.DormitoryAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DormitoryAdminServiceImpl implements DormitoryAdminService
{
    @Autowired
    private DormitoryAdminMapper dormitoryAdminMapper;

    /**
     * 获取所有宿舍管理员列表
     * @return 宿舍管理员列表
     */
    @Override
    public List<DormitoryAdmin> list() { return dormitoryAdminMapper.list(); }

    /**
     * 根据指定字段搜索宿舍管理员
     * @param key 搜索字段，可选值："username"(用户名)、"name"(姓名)、"telephone"(电话)
     * @param value 搜索关键词
     * @return 符合条件的宿舍管理员列表
     */
    @Override
    public List<DormitoryAdmin> search(String key, String value)
    {
        if (key.equals("")) return dormitoryAdminMapper.list();
        List<DormitoryAdmin> list = null;
        switch (key)
        {
            case "username":
                list = dormitoryAdminMapper.searchByUsername(value);
                break;
            case "name":
                list = dormitoryAdminMapper.searchByName(value);
                break;
            case "telephone":
                list = dormitoryAdminMapper.searchByTelephone(value);
                break;
        }
        return list;
    }


    /**
     * 添加新的宿舍管理员
     * @param dormitoryAdmin 要添加的宿舍管理员对象
     */
    @Override
    public void add(DormitoryAdmin dormitoryAdmin)
    {
        dormitoryAdminMapper.add(dormitoryAdmin);
    }

    /**
     * 删除指定ID的宿舍管理员
     * @param id 要删除的宿舍管理员ID
     */
    @Override
    public void delete(Integer id)
    {
        dormitoryAdminMapper.delete(id);
    }

    /**
     * 更新宿舍管理员信息
     * @param dormitoryAdmin 更新后的宿舍管理员对象
     */
    @Override
    public void update(DormitoryAdmin dormitoryAdmin)
    {
        dormitoryAdminMapper.update(dormitoryAdmin);
    }
}