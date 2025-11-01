package com.tsola2002.bookcomposite.controller;

import com.tsola2002.bookcomposite.dto.BookDTO;
import com.tsola2002.bookcomposite.service.BookCompositeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/composite/books")
public class BookCompositeController {

    private final BookCompositeService bookCompositeService;

    public BookCompositeController(BookCompositeService bookCompositeService) {
        this.bookCompositeService = bookCompositeService;
    }

    @GetMapping
    public List<BookDTO> getAllBooks() {
        return bookCompositeService.getAllBooks();
    }

    @PostMapping
    public BookDTO createBook(@RequestBody BookDTO bookDTO) {
        return bookCompositeService.createBook(bookDTO);
    }
}
