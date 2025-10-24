package com.mjw.mvcdemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoardDTO {
    private int num;
    private String title;
    private String content;
    private String id;
    private Date postdate;
    private int visitcount;
}
