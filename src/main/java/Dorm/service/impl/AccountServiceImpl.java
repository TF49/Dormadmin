package Dorm.service.impl;
/**
 * AccountService的实现类
 */

import Dorm.dto.AccountDto;
import Dorm.entity.DormitoryAdmin;
import Dorm.entity.SystemAdmin;
import Dorm.form.AccountForm;
import Dorm.mapper.DormitoryAdminMapper;
import Dorm.mapper.SystemAdminMapper;
import Dorm.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService
{
    @Autowired
    private SystemAdminMapper systemAdminMapper;
    @Autowired
    private DormitoryAdminMapper dormitoryAdminMapper;

    @Override
    public AccountDto login(AccountForm accountForm)
    {
        AccountDto dto = new AccountDto<>();
        //判断用户类型：系统管理员、宿舍管理员
        switch (accountForm.getType())
        {
            //case中的字符串为表单中的用户类型选项值
            case "system":
                SystemAdmin systemAdmin = systemAdminMapper.findByUsername(accountForm.getUsername());
                //如果等于空则用户名是错误的
                if(systemAdmin == null)
                {
                    dto.setCode(-1);
                }
                else
                {
                    //密码错误
                    if(!systemAdmin.getPassword().equals(accountForm.getPassword()))
                    {
                        dto.setCode(-2);
                        //全部正确
                    }
                    else
                    {
                        dto.setCode(0);
                        dto.setAdmin(systemAdmin);
                    }
                }
                break;
            case "dormitory":
                //宿舍管理员实现逻辑
                DormitoryAdmin dormitoryAdmin = dormitoryAdminMapper.findByUserName(accountForm.getUsername());
                if(dormitoryAdmin == null)
                {
                    dto.setCode(-1);
                }
                else
                {
                    if(!dormitoryAdmin.getPassword().equals(accountForm.getPassword())){
                        dto.setCode(-2);
                    }
                    else
                    {
                        dto.setCode(0);
                        dto.setAdmin(dormitoryAdmin);
                    }
                }
                break;
        }
        return dto;
    }
}