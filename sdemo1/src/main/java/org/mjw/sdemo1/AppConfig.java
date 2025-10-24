package org.mjw.sdemo1;

import org.mjw.sdemo1.Sample.SampleDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public SampleDTO myDTO1() {
        String[] hobby={"수영", "잠자기"};
        return new SampleDTO("김다혜","20",hobby);
    }
    @Bean
    public SampleDTO myDTO2() {
        String[] hobby={"골프", "잠자기"};
        return new SampleDTO("진영랑","20",hobby);
    }

}
