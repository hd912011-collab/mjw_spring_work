package com.mjw.mvcdemo.service;

import com.mjw.mvcdemo.dto.BoardDTO;
import com.mjw.mvcdemo.mapper.BoardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
    @Autowired
    private BoardMapper boardMapper;

    @Override
    public List<BoardDTO> getBoardList() {
        return boardMapper.selectAll();
    }

    @Override
    public int insertBoard(BoardDTO boardDTO) {
        int result =boardMapper.insert(boardDTO);
        return result;
    }
    @Transactional
    @Override
    public BoardDTO getBoard(int num) {
        int result=boardMapper.updateVisitcount(num);
        return boardMapper.selectBoard(num);
    }

    @Override
    public int modifyBoard(BoardDTO boardDTO) {
        return boardMapper.updateBoard(boardDTO);
    }

    @Override
    public int removeBoard(int num) {
        return boardMapper.deleteBoard(num);
    }
}
