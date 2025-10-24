package com.mjw.todopro;

import com.mjw.todopro.domain.TodoVO;
import com.mjw.todopro.mapper.TodoMapper;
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
public class TodoTest {
    @Autowired
    private DataSource dataSource;
    @Autowired(required = false)
    private TodoMapper todoMapper;
    @Test
    public void getListTest(){
        List<TodoVO> todoList = todoMapper.getTodoList();
        for (TodoVO todoVO : todoList) {
            log.info(todoVO.toString());
        }
    }

    @Test
    public void testConnect(){
        try{
            Connection con=dataSource.getConnection();
            log.info("Connected to database successfully"+con);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
