package Dorm.controller;
/**
 * 学生管理控制器类
 */
import Dorm.entity.Student;
import Dorm.service.StudentService;
import Dorm.service.DormitoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController
{
    @Autowired
    private StudentService studentService;

    @Autowired
    private DormitoryService dormitoryService;

    @GetMapping("/list")
    public ModelAndView list()
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("studentAdmin");
        modelAndView.addObject("list", studentService.list());
        modelAndView.addObject("dormitoryList", dormitoryService.availableList());
        return modelAndView;
    }

    //添加
    @PostMapping("/add")
    public String add(Student student)
    {
        studentService.add(student);
        return "redirect:/student/list";
    }

    //修改
    @PostMapping("/update")
    public String update(Student student)
    {
        studentService.update(student);
        return "redirect:/student/list";
    }

    //删除
    @GetMapping("/delete")
    public String delete(Student student)
    {
        studentService.delete(student);
        return "redirect:/student/list";
    }

    //搜索
    @PostMapping("/search")
    public ModelAndView search(String key, String value)
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("studentAdmin");
        modelAndView.addObject("list", studentService.search(key, value));
        modelAndView.addObject("dormitoryList", dormitoryService.availableList());
        return modelAndView;
    }

    //在缺勤登记页面，根据宿舍id查找学生
    @PostMapping("/findByDormitoryId")
    @ResponseBody
    public List<Student> findByDormitoryId(Integer dormitoryId)
    {
        return studentService.findByDormitoryId(dormitoryId);
    }
}
