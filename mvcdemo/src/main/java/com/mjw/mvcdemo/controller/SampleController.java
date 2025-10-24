package com.mjw.mvcdemo.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Log4j2
@Controller
public class SampleController {
    @GetMapping("/ex2")
    public String ex2(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("name", "abc");
        redirectAttributes.addAttribute("age", "12");
        return "redirect:/ex3";
    }
    @GetMapping("/ex3")
    public void ex3(@RequestParam("age") int age, Model model) {
        model.addAttribute("age", age);
        log.info("ex3");
    }
    public void ex33(String name, int age, Model model) {

    }

    @GetMapping("/ex/ex01")
    public void ex01(){
        log.info("ex");
    }

    @GetMapping("/hello")
    public void hello(){
        log.info("hello. controller");
    }

    @GetMapping("/test")
    public String test01(){
        return "test01";
    }

    @GetMapping("/home")
    public String home(){
        return "home";
    }
}
