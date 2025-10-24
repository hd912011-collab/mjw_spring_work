package org.mjw.sdemo1.Sample;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@Log4j2
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "file:src/main/webapp/WEB-INF/test-context.xml")
public class SampleTest {
    @Autowired
    private Sample sample;

    @Autowired
    @Qualifier("sample1")
    private SampleDTO sampleDTO1;
    @Autowired
    @Qualifier("sample2")
    private SampleDTO sampleDTO2;

    @Test
    public void test1(){
        SampleDTO sampleDTO = new SampleDTO();
        String[] hobby={"수영","잠자기","여행"};
        sampleDTO.setHobby(hobby);
        sampleDTO.setAge("20");
        sampleDTO.setName("홍길동");
        log.info(sampleDTO);
    }

    @Test
    public void test2(){
//        ApplicationContext context = new ClassPathXmlApplicationContext("/test-context.xml");
//        SampleDTO sampleDTO = context.getBean("sample2", SampleDTO.class);
        log.info(sampleDTO1);
        log.info(sampleDTO2);
        log.info(sample);
    }
}
