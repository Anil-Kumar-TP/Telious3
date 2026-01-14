package com.telious3.Anil.service;

import com.telious3.Anil.entities.Book;

import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    Book getBookById(Long id);
}
