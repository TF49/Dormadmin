package Dorm.controller;
/**
 * 学生迁出控制器类
 */

import Dorm.entity.Moveout;
import Dorm.service.MoveoutService;
import Dorm.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/moveout")
public class MoveoutController {

    @Autowired
    private StudentService studentServie;
    @Autowired
    private MoveoutService moveoutService;

    //查询所有状态为“入住”的学生
    @GetMapping("/list")
    public ModelAndView list()
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("moveoutAdmin");
        modelAndView.addObject("list", studentServie.moveoutList());
        return modelAndView;
    }

    //搜索状态为“入住”的学生
    @PostMapping("/search")
    public ModelAndView search(String key,String value)
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("moveoutAdmin");
        modelAndView.addObject("list", studentServie.searchForMoveoutList(key, value));
        return modelAndView;
    }

    //迁出学生
    @PostMapping("/register")
    public String register(Moveout moveout)
    {
        studentServie.moveout(moveout);
        return "redirect:/moveout/list";
    }

    //所有迁出记录
    @GetMapping("/record")
    public ModelAndView record()
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("moveoutRecord");
        modelAndView.addObject("list", moveoutService.list());
        return modelAndView;
    }

    //查询迁出迁出记录
    @PostMapping("/recordSearch")
    public ModelAndView recordSearch(String key,String value)
    {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("moveoutRecord");
        modelAndView.addObject("list", moveoutService.search(key, value));
        return modelAndView;
    }
}