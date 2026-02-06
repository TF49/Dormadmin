package Dorm.controller;


import Dorm.entity.*;
import Dorm.service.AbsentService;
import Dorm.service.BuildingService;
import Dorm.service.DormitoryService;
import Dorm.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/absent")
public class AbsentController
{

    @Autowired
    private AbsentService absentService;
    @Autowired
    private BuildingService buildingService;
    @Autowired
    private DormitoryService dormitoryService;
    @Autowired
    private StudentService studentServie;

    @GetMapping("/list")
    //读取缺勤列表
    public ModelAndView list()
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("absentRecord");
        modelAndView.addObject("list", absentService.list());
        return modelAndView;
    }

    @PostMapping("/search")
    //搜索缺勤
    public ModelAndView search(String key,String value)
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("absentRecord");
        modelAndView.addObject("list", absentService.search(key, value));
        return modelAndView;
    }

    @GetMapping("/init")
    //缺勤登记界面，返回楼宇列表、宿舍列表（根据楼宇id）和学生列表(根据宿舍id)
    public ModelAndView init()
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("absentRegister");
        List<Building> buildingList = buildingService.list();
        modelAndView.addObject("buildingList", buildingList);
        List<Dormitory> dormitoryList = dormitoryService.findByBuildingId(buildingList.get(0).getId());
        modelAndView.addObject("dormitoryList", dormitoryList);
        List<Student> studentList = studentServie.findByDormitoryId(dormitoryList.get(0).getId());
        modelAndView.addObject("studentList", studentList);
        return modelAndView;
    }

    @PostMapping("/save")
    //获取当前登陆宿管id，执行缺勤登记，执行完毕后跳转到缺勤登记界面
    public String save(Absent absent, HttpSession session)
    {
        DormitoryAdmin dormitoryAdmin = (DormitoryAdmin) session.getAttribute("dormitoryAdmin");
        absent.setDormitoryAdminId(dormitoryAdmin.getId());
        absentService.save(absent);
        return "redirect:/absent/init";
    }
}