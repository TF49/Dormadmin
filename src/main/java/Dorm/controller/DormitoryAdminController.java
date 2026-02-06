package Dorm.controller;
/**
 * 宿舍管理员管理控制器类
 */

import Dorm.entity.DormitoryAdmin;
import Dorm.service.DormitoryAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/dormitoryAdmin")
public class DormitoryAdminController
{
    @Autowired
    private DormitoryAdminService dormitoryAdminService;
    
    /**
     * 查询所有宿舍管理员信息
     * @return 包含宿舍管理员列表的ModelAndView对象
     */
    @GetMapping("/list")
    public ModelAndView list()
    {
        ModelAndView modelAndView = new ModelAndView();
        // 设置视图名称，对应前台页面为dormitoryAdminList.jsp
        modelAndView.setViewName("dormitoryAdmin");
        modelAndView.addObject("list", dormitoryAdminService.list());
        return modelAndView;
    }
    
    /**
     * 根据指定字段搜索宿舍管理员
     * @param key 搜索字段，可选值："username"(用户名)、"name"(姓名)、"telephone"(电话)
     * @param value 搜索关键词
     * @return 包含搜索结果的ModelAndView对象
     */
    @PostMapping("/search")
    public ModelAndView search(String key, String value)
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("dormitoryAdmin");
        modelAndView.addObject("list", dormitoryAdminService.search(key, value));
        return modelAndView;
    }
    
    /**
     * 添加新的宿舍管理员
     * @param dormitoryAdmin 要添加的宿舍管理员对象
     * @return 重定向到宿舍管理员列表页面
     */
    @PostMapping("/add")
    public String add(DormitoryAdmin dormitoryAdmin)
    {
        // 调用服务层添加宿舍管理员
        this.dormitoryAdminService.add(dormitoryAdmin);
        return "redirect:/dormitoryAdmin/list";
    }
    
    /**
     * 删除指定ID的宿舍管理员
     * @param id 要删除的宿舍管理员ID
     * @return 重定向到宿舍管理员列表页面
     */
    @PostMapping("/delete")
    public String delete(Integer id)
    {
        // 调用服务层删除指定ID的宿舍管理员
        this.dormitoryAdminService.delete(id);
        return "redirect:/dormitoryAdmin/list";
    }
    
    /**
     * 更新宿舍管理员信息
     * @param dormitoryAdmin 更新后的宿舍管理员对象
     * @return 重定向到宿舍管理员列表页面
     */
    @PostMapping("/update")
    public String update(DormitoryAdmin dormitoryAdmin)
    {
        // 调用服务层更新宿舍管理员信息
        this.dormitoryAdminService.update(dormitoryAdmin);
        return "redirect:/dormitoryAdmin/list";
    }
}