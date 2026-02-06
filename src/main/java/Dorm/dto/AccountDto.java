package Dorm.dto;

import lombok.Data;

@Data
public class AccountDto<T>
{
    /**
     * code定义登陆状态
     * -1 用户名错误
     * -2 密码错误
     * 0 登录成功
     */
    private Integer code;
    //由于用户类型有系统管理员和宿舍管理员，所以不能返回具体的SystemAdmin类，通过泛型定义用户选择什么类型就返回那种用户类
    private T admin;
}