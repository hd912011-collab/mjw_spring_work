package org.mjw.sdemo1;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mjw.sdemo1.Sample.SampleDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@Log4j2
@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {AppConfig.class})
public class SampleTest2 {
    @Autowired
    @Qualifier("myDTO1")
    private SampleDTO sampleDTO1;
    @Autowired
    @Qualifier("myDTO2")
    private SampleDTO sampleDTO2;

    @Test
    public void test1() {
        log.info("sampleDTO1");
        log.info("sampleDTO2");
    }
}
