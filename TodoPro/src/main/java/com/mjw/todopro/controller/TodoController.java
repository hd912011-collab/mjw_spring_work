package com.mjw.todopro.controller;

import com.mjw.todopro.dto.PageRequestDTO;
import com.mjw.todopro.dto.TodoDTO;
import com.mjw.todopro.service.TodoService;
import jakarta.validation.Valid;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Log4j2
@RequestMapping("/todo")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @GetMapping("list")
    public void list(@Valid PageRequestDTO pageRequestDTO, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            pageRequestDTO=PageRequestDTO.builder().build();
        }
        model.addAttribute("pageRequestDTO",pageRequestDTO);
        model.addAttribute("responseDTO",todoService.getPageTodoList(pageRequestDTO));
    }

    //@GetMapping("list")
    public void todoList(Model model){
        model.addAttribute("todoList",todoService.findAll());
    }
    @GetMapping("register")
    public void register(){
        log.info("register");
    }

    @PostMapping("register")
    public String register(@Valid TodoDTO todoDTO, BindingResult bindingResult,
                           RedirectAttributes redirectAttributes ){
        log.info("register");
        if(bindingResult.hasErrors()){
            log.info("bindingResult.hasErrors()");
            redirectAttributes.addFlashAttribute("errors",bindingResult);
            return "redirect:/todo/register";
        }
        int result=todoService.insertTodo(todoDTO);
        if(result==1){
            return "redirect:/todo/list";
        }else{
            return "redirect:/todo/register";
        }
    }

    @GetMapping({"view", "modify"})
    public void viewTodo(@RequestParam("tno") int tno, PageRequestDTO pageRequestDTO,Model model){
        model.addAttribute("todo",todoService.getTodo(tno));
    }
    @PostMapping("modify")
    public String modifyTodo(TodoDTO todoDTO, PageRequestDTO pageRequestDTO,Model model){
        log.info("modifyTodo:"+todoDTO);
        int result=todoService.modifyTodo(todoDTO);
        if(result==1){
            return "redirect:/todo/view?tno="+todoDTO.getTno();
        }else{
            return "redirect:/todo/modify?tno="+todoDTO.getTno();
        }
    }
    @GetMapping("remove")
    public String deleteTodo(@RequestParam("tno") int tno){
        log.info("deleteTodo:"+tno);
        int result=todoService.removeTodo(tno);
        if(result==1){
            return "redirect:/todo/list";
        }else{
            return "redirect:/todo/view?tno="+tno;
        }
    }
}
