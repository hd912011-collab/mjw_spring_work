package org.mjw.sdemo1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BoardDTO {
    private int bno;
    private String title;
    private String content;
    private String author;
    private Date created;
}
