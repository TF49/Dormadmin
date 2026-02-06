package Dorm.service;
/**
 * 用户登陆业务逻辑接口
 */

import Dorm.dto.AccountDto;
import Dorm.form.AccountForm;

public interface AccountService
{
    public AccountDto login(AccountForm accountForm);
}