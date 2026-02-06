package Dorm.controller;

import Dorm.entity.Building;
import Dorm.service.BuildingService;
import Dorm.service.DormitoryAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/building")
public class BuildingController
{
    @Autowired
    private BuildingService buildingService;
    @Autowired
    private DormitoryAdminService dormitoryAdminService;

    @GetMapping("/list")
    //查询
    public ModelAndView list()
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("buildingAdmin");
        modelAndView.addObject("list", buildingService.list());
        modelAndView.addObject("dormitoryAdminList", dormitoryAdminService.list());
        return modelAndView;
    }

    @PostMapping("/search")
    //搜索
    public ModelAndView search(String key, String value)
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("buildingAdmin");
        modelAndView.addObject("list", buildingService.search(key, value));
        modelAndView.addObject("dormitoryAdminList", dormitoryAdminService.list());
        return modelAndView;
    }

    @PostMapping("/add")
    //添加
    public String add(Building building)
    {
        buildingService.add(building);
        return "redirect:/building/list";
    }

    @PostMapping("/update")
    //修改
    public String update(Building building)
    {
        buildingService.update(building);
        return "redirect:/building/list";
    }

    @PostMapping("/delete")
    //删除
    public String delete(Integer id)
    {
        buildingService.delete(id);
        return "redirect:/building/list";
    }
}
