package org.mjw.sdemo1.mapper;

import lombok.extern.log4j.Log4j2;
import org.apache.ibatis.annotations.Mapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mjw.sdemo1.dto.BoardDTO;
import org.mjw.sdemo1.dto.MemberDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

@Log4j2
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "file:src/main/webapp/WEB-INF/root-context.xml")
public class MapperTest {
    @Autowired(required = false)
    private TimeMapper timeMapper;
    @Autowired(required = false)
    private BoardMapper boardMapper;
    @Autowired(required = false)
    private MemberMapper memberMapper;

    @Test
    void getBoardList(){
        List<BoardDTO> boardList = boardMapper.boardList();
        for(BoardDTO boardDTO : boardList){
            log.info(boardDTO.toString());
        }
    }

    @Test
    void getBoard(){
        BoardDTO dto=boardMapper.getBoard(1);
        log.info(dto.toString());
    }

    @Test
    void insertBoardTest(){
        BoardDTO boardDTO=new BoardDTO();
        boardDTO.setTitle("insert Title");
        boardDTO.setContent("insert Content");
        boardDTO.setAuthor("mjw");
        int result=boardMapper.insertBoard(boardDTO);
        log.info(result+"개 데이터 입력 성공");
    }

    @Test
    void updateBoardTest(){
        BoardDTO boardDTO=new BoardDTO();
        boardDTO.setBno(1);
        boardDTO.setTitle("update Title");
        boardDTO.setContent("update content");
        boardDTO.setAuthor("mjw");
        int result=boardMapper.updateBoard(boardDTO);
        log.info(result+"개 데이터 변경 성공");
    }

    @Test
    void deleteBoardTest(){
        int result=boardMapper.deleteBoard(1);
        log.info(result+"개 데이터 삭제 성공");
    }

    @Test
    void getMemberList(){
        List<MemberDTO> memberList = memberMapper.memberList();
        for(MemberDTO memberDTO : memberList){
            log.info(memberDTO.toString());
        }
    }

    @Test
    void getMemberTest(){
        MemberDTO dto=memberMapper.getMember(1);
        log.info(dto.toString());
    }

    @Test
    void insertMemberTest(){
        MemberDTO memberDTO=new MemberDTO();
        memberDTO.setUsername("insert username");
        memberDTO.setPass("insert password");
        memberDTO.setName("mjw");
        int result=memberMapper.insertMember(memberDTO);
        log.info(result+"개 데이터 입력 성공");
    }

    @Test
    void updateMemberTest(){
        MemberDTO memberDTO=new MemberDTO();
        memberDTO.setMno(1);
        memberDTO.setUsername("update username");
        memberDTO.setPass("update password");
        memberDTO.setName("mjw");
        int result=memberMapper.updateMember(memberDTO);
        log.info(result+"개 데이터 변경 성공");
    }

    @Test
    void deleteMemberTest(){
        int result=memberMapper.deleteMember(1);
        log.info(result+"개 데이터 삭제 성공");
    }

    @Test
    void getTime(){
        log.info(timeMapper.getTime());
    }
}
