package com.telious3.Anil.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookIssueReportDto {

    private Long id;
    private String memberName;
    private String bookTitle;
    private LocalDate issueDate;
    private LocalDate returnDate;

}
