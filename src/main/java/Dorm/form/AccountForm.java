package Dorm.form;

import lombok.Data;

/**
 * 登陆表单信息类
 */
@Data
public class AccountForm
{
    private String username;
    private String password;
    private String type;//用户类型
}