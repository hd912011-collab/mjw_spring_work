package com.mjw.mvcdemo.service;

import com.mjw.mvcdemo.dto.BoardDTO;

import java.util.List;

public interface BoardService {
    List<BoardDTO> getBoardList();
    int insertBoard(BoardDTO boardDTO);
    BoardDTO getBoard(int num);
    int modifyBoard(BoardDTO boardDTO);
    int removeBoard(int num);
}
