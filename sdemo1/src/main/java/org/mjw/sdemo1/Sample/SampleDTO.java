package org.mjw.sdemo1.Sample;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SampleDTO {
    private String name;
    private String age;
    private String[] hobby;
}
