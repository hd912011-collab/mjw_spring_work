package com.mjw.todopro.mapper;

import com.mjw.todopro.domain.TodoVO;
import com.mjw.todopro.dto.PageRequestDTO;

import java.util.List;

public interface TodoMapper {
    List<TodoVO> selectPageTodoList(PageRequestDTO pageRequestDTO);
    int getCount(PageRequestDTO pageRequestDTO);
    List<TodoVO> getTodoList();
    int insertTodo(TodoVO todoVO);
    TodoVO getTodo(int tno);
    int updateTodo(TodoVO todoVO);
    int deleteTodo(int tno);
}
