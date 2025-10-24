package com.mjw.mvcdemo.mapper;

import com.mjw.mvcdemo.dto.BoardDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
//@Mapper
public interface BoardMapper {
    List<BoardDTO> selectAll();
    int insert(BoardDTO boardDTO);
    BoardDTO selectBoard(int num);
    int updateVisitcount(int num);
    int updateBoard(BoardDTO boardDTO);
    int deleteBoard(int num);


}
