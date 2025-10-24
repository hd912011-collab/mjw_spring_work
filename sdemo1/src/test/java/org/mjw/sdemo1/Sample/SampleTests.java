package org.mjw.sdemo1.Sample;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Log4j2
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "file:src/main/webapp/WEB-INF/root-context.xml")
public class SampleTests {
    @Autowired
    DataSource ds;
    @Autowired
    DataSource ds2;
    @Autowired
    DataSource ds3;
    @Autowired
    private SampleService sampleService;
    @Autowired
    private SampleDAO sampleDAO;

    @Test
    public void test1(){
        log.info("sampleService");
        log.info("sampleDAO");
    }
    @Test
    public void test2(){
        try{
            Connection conn = ds.getConnection();
            log.info("mysqldb 연결"+conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Test
    public void test3(){
        try{
            Connection conn = ds2.getConnection();
            log.info("oracle 연결"+conn);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
