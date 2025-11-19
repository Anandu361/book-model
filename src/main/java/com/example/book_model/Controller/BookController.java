package com.example.book_model.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.book_model.Models.BookModel;
import com.example.book_model.Repository.BookRepository;

@Controller
public class BookController {
	
	@Autowired
	private BookRepository bookrepository;
	
	@GetMapping("/books")
	public String Books(Model model) {
		model.addAttribute("message", "Enter Book details:");
		return "BooksTable";
	}
	
	@PostMapping("/save-books")
	public String BookList(BookModel bookdata, Model model) {
		BookModel booktable = new BookModel();
		booktable.setAuthor_name(bookdata.getAuthor_name());
		booktable.setBook_title(bookdata.getBook_title());
		booktable.setPrice(bookdata.getPrice());
		bookrepository.save(booktable);
		
		model.addAttribute("Message", "Book added");
		return "BooksTable";
	}
	
	@GetMapping("/book-list")
	public String showBooks(Model model) {
		Iterable<BookModel> booklist = bookrepository.findAll();
		model.addAttribute("booklist", booklist);
		return "BooksList";
	}
}