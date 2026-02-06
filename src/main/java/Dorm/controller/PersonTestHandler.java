package Dorm.controller;

import Dorm.entity.PersonTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import Dorm.service.PersonTestService;

/**
 * 人员测试控制器类，用于处理人员信息的增删改查操作
 */
@Controller
@RequestMapping("/person")
public class PersonTestHandler
{
    /*
        @Autowired与@Resource的区别：
        1.@Autowired是Spring框架特有，@Resource是JavaEE中的标准，任何框架都支持
        2.@Autowired默认按照类注入，@Resource默认按照名称注入
        实际工作中，推荐使用@Resource注解
    * */
    @Autowired
    private PersonTestService personTestService;

    /**
     * 查询所有人员信息
     * 
     * @return ModelAndView 包含所有人员信息的视图模型
     */
    @GetMapping("/find")
    public ModelAndView findAll()
    {
        // 创建视图模型并设置视图名称
        ModelAndView mav = new ModelAndView("/view");
        // 将查询到的所有人员信息添加到模型中
        mav.addObject("list", personTestService.selectAll());
        return mav;
    }

    /**
     * 添加新人员信息
     * 
     * @param person 要添加的人员对象
     * @return ModelAndView 重定向到人员查询页面
     */
    @PostMapping("/add")
    public ModelAndView addPerson(@ModelAttribute PersonTest person)
    {
        // 调用服务层添加人员信息
        personTestService.addPerson(person);
        ModelAndView mav = new ModelAndView("redirect:/person/find");
        return mav;
    }

    /**
     * 根据ID删除人员信息
     * 
     * @param id 要删除的人员ID
     * @return ModelAndView 重定向到人员查询页面
     */
    @GetMapping("/delete/{id}")
    public ModelAndView deletePerson(@PathVariable int id)
    {
        // 调用服务层删除指定ID的人员信息
        personTestService.deletePerson(id);
        ModelAndView mav = new ModelAndView("redirect:/person/find");
        return mav;
    }
}