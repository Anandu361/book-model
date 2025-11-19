package com.example.book_model.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.book_model.Models.BookModel;

public interface BookRepository extends JpaRepository<BookModel, Integer>{
	
}