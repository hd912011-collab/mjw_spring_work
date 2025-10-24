package com.mjw.todopro.service;

import com.mjw.todopro.dto.PageRequestDTO;
import com.mjw.todopro.dto.PageResponseDTO;
import com.mjw.todopro.dto.TodoDTO;
import com.mjw.todopro.domain.TodoVO;
import com.mjw.todopro.mapper.TodoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {
    private final TodoMapper todoMapper;
    private final ModelMapper modelMapper;

    @Override
    public List<TodoDTO> findAll() {
        List<TodoVO> todoVOs=todoMapper.getTodoList();
        List<TodoDTO> todoList=todoVOs.stream()
                .map(vo->modelMapper.map(vo,TodoDTO.class))
                .collect(Collectors.toList());
//        List<TodoDTO> todoDTOs=new ArrayList<>();
//        for(TodoVO todoVO:todoVOs){
//            TodoDTO todoDTO=new TodoDTO();
//            todoDTO.setTno(todoVO.getTno());
//            todoDTO.setTitle(todoVO.getTitle());
//            ...
//              todoDTOs.add(todoDTO);
//        }
        return todoList;
    }

    @Override
    public int insertTodo(TodoDTO todoDTO) {
        log.info("insertTodo"+todoDTO);
        TodoVO vo=modelMapper.map(todoDTO,TodoVO.class);
        int result=todoMapper.insertTodo(vo);
        return result;
    }

    @Override
    public TodoDTO getTodo(int tno) {
        TodoVO todoVO=todoMapper.getTodo(tno);
        TodoDTO todoDTO=modelMapper.map(todoVO,TodoDTO.class);
        return todoDTO;
    }

    @Override
    public int modifyTodo(TodoDTO todoDTO) {
        TodoVO vo=modelMapper.map(todoDTO,TodoVO.class);
        int result=todoMapper.updateTodo(vo);
        return result;
    }

    @Override
    public int removeTodo(int tno) {
        int result=todoMapper.deleteTodo(tno);
        return result;
    }

    @Override
    public PageResponseDTO getPageTodoList(PageRequestDTO pageRequestDTO) {
        log.info("SERVICE!!!!getPageTodoList"+pageRequestDTO);
        List<TodoVO> voList=todoMapper.selectPageTodoList(pageRequestDTO);
        List<TodoDTO> dtoList=voList.stream()
                .map(vo->modelMapper.map(vo,TodoDTO.class))
                .collect(Collectors.toList());
        int total=todoMapper.getCount(pageRequestDTO);

        PageResponseDTO<TodoDTO> pageResponseDTO=PageResponseDTO.<TodoDTO>withAll()
                .dtoList(dtoList)
                .total(total)
                .pageRequestDTO(pageRequestDTO)
                .build();

        return pageResponseDTO;
    }
}
