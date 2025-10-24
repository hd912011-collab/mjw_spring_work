package com.mjw.todopro.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TodoDTO {
    private Long tno;
    @NotEmpty
    private String title;
    @NotEmpty
    private String content;
    @Future // 미래의 값 지정
    private LocalDate duedate;
    @NotEmpty
    private String writer;
    private boolean finished;
}
