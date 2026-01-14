package com.telious3.Anil.repositories;

import com.telious3.Anil.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

}
