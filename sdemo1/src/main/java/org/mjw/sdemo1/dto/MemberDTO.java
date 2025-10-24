package org.mjw.sdemo1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberDTO {
    private int mno;
    private String username;
    private String pass;
    private String name;
    private Date regdate;
}
