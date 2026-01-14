package com.telious3.Anil.service;

import java.time.LocalDate;

public interface BookIssueService {

    void issueBook(Long memberId, Long bookId, LocalDate issueDate, LocalDate returnDate);
}
