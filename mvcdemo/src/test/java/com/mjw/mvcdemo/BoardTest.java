package com.mjw.mvcdemo;

import com.mjw.mvcdemo.dto.BoardDTO;
import com.mjw.mvcdemo.mapper.BoardMapper;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.List;

@Log4j2
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "file:src/main/webapp/WEB-INF/root-context.xml")
public class BoardTest {
    @Autowired
    private DataSource dataSource;
    @Autowired(required = false)
    private BoardMapper boardMapper;

    @Test
    public void dbConnTest(){
        try{
            Connection connection = dataSource.getConnection();
            log.info("Connection");
            log.info("db 연결 성공");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    @Test
    public void boardMapperTest(){
        List<BoardDTO> boardList = boardMapper.selectAll();
        for(BoardDTO boardDTO : boardList){
            log.info(boardDTO);
        }
    }
}
