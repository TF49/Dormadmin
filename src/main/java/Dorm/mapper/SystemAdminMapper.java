package Dorm.mapper;
/**
 * 系统管理员查询接口
 */

import Dorm.entity.SystemAdmin;

public interface SystemAdminMapper
{
    public SystemAdmin findByUsername(String username);
}