package com.mjw.todopro.domain;

import lombok.*;

import java.time.LocalDate;

@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TodoVO {
    private Long tno;
    private String title;
    private String content;
    private LocalDate duedate;
    private String writer;
    private boolean finished;

}
