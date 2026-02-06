package Dorm.controller;

import Dorm.dto.AccountDto;
import Dorm.form.AccountForm;
import Dorm.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import javax.servlet.http.HttpSession;

/**
 * 用户登陆和退出的控制器类
 */

@Controller
@RequestMapping("/account")
public class AccountController
{

    @Autowired
    private AccountService accountService;

    /**
     * 处理用户登录请求
     * 
     * @param accountForm 登录表单信息，包含用户名、密码和用户类型
     * @param session HTTP会话，用于存储用户登录信息
     * @return ModelAndView 视图和数据模型，根据登录结果返回不同页面
     */
    @PostMapping("/login")
    public ModelAndView login(AccountForm accountForm, HttpSession session)
    {
        AccountDto accountDto = accountService.login(accountForm);
        ModelAndView modelAndView = new ModelAndView();
        
        // 根据登录验证结果进行不同处理
        switch (accountDto.getCode())
        {
            case -1:
                // 用户名不存在，返回登录页面并显示错误信息
                modelAndView.setViewName("index");
                modelAndView.addObject("usernameError", "用户名不存在");
                break;
            case -2:
                // 密码错误，返回登录页面并显示错误信息
                modelAndView.setViewName("index");
                modelAndView.addObject("passwordError", "密码错误");
                break;
            case 0:
                // 登录成功，根据用户类型设置不同的会话和视图
                switch (accountForm.getType())
                {
                    case "system":
                        modelAndView.setViewName("systemMain");
                        session.setAttribute("systemAdmin", accountDto.getAdmin());
                        break;
                    case "dormitory":
                        modelAndView.setViewName("dormitoryMain");
                        session.setAttribute("dormitoryAdmin", accountDto.getAdmin());
                        break;
                }
                break;
        }
        return modelAndView;
    }

    /**
     * 处理用户退出登录请求
     * 
     * @param session HTTP会话，用于清除用户登录信息
     * @return String 返回登录页面
     */
    @GetMapping("/logout")
    public String logout(HttpSession session)
    {
        // 使当前会话失效，清除所有会话数据
        session.invalidate();
        return "index";
    }
}