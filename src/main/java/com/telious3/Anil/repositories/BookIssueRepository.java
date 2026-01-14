package com.telious3.Anil.repositories;

import com.telious3.Anil.dtos.BookIssueReportDto;
import com.telious3.Anil.entities.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {

    @Query("""
    SELECT new com.telious3.Anil.dtos.BookIssueReportDto(
        bi.id,
        bi.member.name,
        bi.book.title,
        bi.issueDate,
        bi.returnDate
    )
    FROM BookIssue bi
""")
    List<BookIssueReportDto> fetchReport();

}
