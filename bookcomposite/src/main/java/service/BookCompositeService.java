package com.tsola2002.bookcomposite.service;

import com.tsola2002.bookcomposite.dto.BookDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookCompositeService {
    private final List<BookDTO> books = new ArrayList<>();

    public List<BookDTO> getAllBooks() {
        return books;
    }

    public BookDTO createBook(BookDTO book) {
        books.add(book);
        return book;
    }
}
