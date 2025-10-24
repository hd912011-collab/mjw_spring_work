package org.mjw.sdemo1.mapper;

import org.apache.ibatis.annotations.Select;
import org.mjw.sdemo1.dto.BoardDTO;

import java.util.List;

public interface BoardMapper {
   // @Select("select * from tblboard")
    List<BoardDTO> boardList();
    BoardDTO getBoard(int bno);
    int insertBoard(BoardDTO boardDTO);
    int updateBoard(BoardDTO boardDTO);
    int deleteBoard(int bno);
}
