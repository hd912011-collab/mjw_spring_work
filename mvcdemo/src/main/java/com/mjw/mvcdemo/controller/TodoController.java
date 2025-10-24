package com.mjw.mvcdemo.controller;

import com.mjw.mvcdemo.dto.SampleDTO;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Log4j2
@Controller
@RequestMapping("/todo")
public class TodoController {
    @GetMapping("detail/{num}")
    public String detail(@PathVariable("num") int num){
        log.info("detail"+num);
        return "todo/detail";   //WEB-INF/views/+전달값+.jsp
    }

    //@RequestMapping(value = "list", method = RequestMethod.GET)
    @GetMapping("list")
    public void list(){
        log.info("list");
        // return "/todo/list";
    }

    //@RequestMapping(value = "register", method = RequestMethod.GET)
    @GetMapping("register")
    public void registerGet(){
        log.info("registerGet");
        //return "/todo/register"
    }

    //@RequestMapping(value = "register", method = RequestMethod.POST)
    //@PostMapping("register")
    public String registerPost(@RequestParam("name")String name, @RequestParam("age") int age){
        log.info("registerPost:"+name+","+age);
        return "redirect:/todo/list";
    }
    @PostMapping("register")
    public String registerPostOjb(SampleDTO sampleDTO, Model model){
        log.info("registerPostOjb:"+sampleDTO);
        model.addAttribute("sample",sampleDTO);
        return "todo/list";
        //return "redirect:/todo/list";
    }
}
