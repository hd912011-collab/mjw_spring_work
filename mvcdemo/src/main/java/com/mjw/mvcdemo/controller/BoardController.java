package com.mjw.mvcdemo.controller;

import com.mjw.mvcdemo.dto.BoardDTO;
import com.mjw.mvcdemo.mapper.BoardMapper;
import com.mjw.mvcdemo.service.BoardService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Log4j2
@Controller
@RequestMapping("/board")
public class BoardController {
    @Autowired
    private BoardService boardService;

    @GetMapping("list")
    public void list(Model model){
        List<BoardDTO> list = boardService.getBoardList();
        model.addAttribute("list",list);
    }
    @GetMapping("register")
    public void register(){
        log.info("register get");
    }
    @PostMapping("register")
    public String register(@ModelAttribute BoardDTO boardDTO){
        int result=boardService.insertBoard(boardDTO);
        if(result==1){
            return "redirect:/board/list";
        }else{
            return "redirect:/board/register";
        }
    }
    @GetMapping({"view", "modify"})
    public void viewAndUpdateBoard(@RequestParam("num") int num, Model model){
        BoardDTO boardDTO = boardService.getBoard(num);
        model.addAttribute("boardDTO",boardDTO);
    }
    @PostMapping("modify")
    public String modifyBoard(BoardDTO boardDTO){
        int result=boardService.modifyBoard(boardDTO);
        if(result==1){
            return "redirect:/board/view?num="+boardDTO.getNum();
        }else{
            return "redirect:/board/modify?num="+boardDTO.getNum();
        }
    }
    @GetMapping("/remove")
    public String deleteBoard(@RequestParam("num") int num){
        int result=boardService.removeBoard(num);
        if(result==1){
            return "redirect:/board/list";
        }else{
            return "redirect:/board/view?num="+num;
        }
    }
}
