package org.mjw.sdemo1.Sample;

import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@ToString
//@RequiredArgsConstructor   //new SampleService(SampleDAO dao);
public class SampleService {
    @Autowired //setSampleDAO(dao)
    private SampleDAO sampleDAO;
    @Autowired
    @Qualifier("normal")
    private ISampleDAO sampleDAO2;
}
