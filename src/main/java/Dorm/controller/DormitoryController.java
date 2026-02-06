package Dorm.controller;

import Dorm.entity.Dormitory;
import Dorm.entity.Student;
import Dorm.service.BuildingService;
import Dorm.service.DormitoryService;
import Dorm.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/dormitory")
public class DormitoryController
{
    @Autowired
    private DormitoryService dormitoryService;
    @Autowired
    private BuildingService buildingService;
    @Autowired
    private StudentService studentService;

    //查询
    @GetMapping("/list")
    public ModelAndView list()
    {
        ModelAndView modelAndView= new ModelAndView();
        modelAndView.setViewName("dormitoryManager");
        modelAndView.addObject("list", dormitoryService.list());
        modelAndView.addObject("buildingList", buildingService.list());
        return modelAndView;
    }

    //搜索
    @PostMapping("/search")
    public ModelAndView search(String key, String value)
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("dormitoryManager");
        modelAndView.addObject("list", dormitoryService.search(key, value));
        modelAndView.addObject("buildingList", buildingService.list());
        return modelAndView;
    }

    //添加
    @PostMapping("/add")
    public String add(Dormitory dormitory)
    {
        dormitoryService.add(dormitory);
        return "redirect:/dormitory/list";
    }

    //修改
    @PostMapping("/update")
    public String update(Dormitory dormitory)
    {
        dormitoryService.update(dormitory);
        return "redirect:/dormitory/list";
    }

    //删除
    @PostMapping("/delete")
    public String delete(Integer id)
    {
        dormitoryService.delete(id);
        return "redirect:/dormitory/list";
    }

    //在缺勤登记页面，根据楼宇id查询宿舍
    @PostMapping("/findByBuildingId")
    @ResponseBody
    public List findByBuildingId(Integer buildingId)
    {
        List<Dormitory> dormitoryList = dormitoryService.findByBuildingId(buildingId);
        List list = new ArrayList();
        if(dormitoryList.size() > 0)
        {
            //根据宿舍id查询学生
            List<Student> studentList = studentService.findByDormitoryId(dormitoryList.get(0).getId());
            //将宿舍和学生添加到列表
            list.add(dormitoryList);
            list.add(studentList);
        }
        else
        {
            list.add(new ArrayList<>());
            list.add(new ArrayList<>());
        }
        return list;
    }
}
