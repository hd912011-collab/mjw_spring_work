package com.mjw.todopro.service;

import com.mjw.todopro.dto.PageRequestDTO;
import com.mjw.todopro.dto.PageResponseDTO;
import com.mjw.todopro.dto.TodoDTO;

import java.util.List;

public interface TodoService {
    List<TodoDTO> findAll();
    int insertTodo(TodoDTO todoDTO);
    TodoDTO getTodo(int tno);
    int modifyTodo(TodoDTO todoDTO);
    int removeTodo(int tno);
    PageResponseDTO getPageTodoList(PageRequestDTO pageRequestDTO);
}
