package com.office.library.book.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.office.library.book.BookDto;

@Controller
@RequestMapping("/book/admin")
public class BookController {

	final private String CLASS_NAME = "[BookController] ";
	
	final private BookService bookService;
	
	@Autowired
	public BookController(BookService bookService) {
		this.bookService = bookService;
		
	}
	
	/*
	 * 도서 등록 양식
	 */
	@GetMapping("/registerBookForm")
	public String registerBookForm() {
		System.out.println(CLASS_NAME.concat("registerBookForm()"));
		
		String nextPage = "admin/book/register_book_form";
		
		return nextPage;
		
	}
	
	/*
	 * 도서 등록 확인
	 */
	@PostMapping("/registerBookConfirm")
	public String registerBookForm(
			BookDto bookDto, 
			@RequestParam("file") MultipartFile file) {
		System.out.println(CLASS_NAME.concat("registerBookForm()"));
		
		String nextPage = "admin/book/register_book_ok";
		
		
		
		return nextPage;
		
	}
	
}
