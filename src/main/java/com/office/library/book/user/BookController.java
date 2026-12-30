package com.office.library.book.user;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.office.library.book.BookDto;
import com.office.library.user.member.UserMemberService;

import lombok.RequiredArgsConstructor;

//@Controller("user.BookController")
@Controller
@RequestMapping("/book/user")
@RequiredArgsConstructor
public class BookController {

	final private String CLASS_NAME = "[BookController] ";
	
	final private BookService bookService;
	final private UserMemberService userMemberService;
	
	// @Autowired
	/*
	public BookController(BookService bookService) {
		this.bookService = bookService;
		
	}
	*/
	
	/*
	 * 도서 검색 확인
	 */
	@GetMapping("/searchBookConfirm")
	public String searchBookConfirm(BookDto bookDto, Model model) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		String nextPage = "user/book/search_book";
		
		List<BookDto> bookDtos =
				bookService.searchBookConfirm(bookDto);
		
		model.addAttribute("bookDtos", bookDtos);
		
		return nextPage;
		
	}
	
	/*
	 * 도서 상세	
	 */
	@GetMapping("/bookDetail")
	public String bookDetail(@RequestParam int b_no, Model model) {
		System.out.println(CLASS_NAME.concat("bookDetail()"));
		
		String nextPage = "user/book/book_detail";
		
		BookDto bookDto = bookService.bookDetail(b_no);
		
		model.addAttribute("bookDto", bookDto);
		
		return nextPage;
		
	}
	
	/*
	 * 도서 대출 확인
	 */
	@GetMapping("/rentalBookConfirm")
	public String rentalBookConfirm(
			@RequestParam int b_no, 
			HttpSession session) {
		System.out.println(CLASS_NAME.concat("rentalBookConfirm()"));
	
		String nextPage = "user/book/rental_book_ok";
		
		Object obj = session.getAttribute("signInedUserMemberID");
		if (obj == null) 
			return "redirect:/user/member/loginForm";

		// 5, gildong
		int u_m_no = userMemberService.getUserMemberNo(String.valueOf(obj));
		int result = bookService.rentalBookConfirm(b_no, u_m_no);
		
		if (result <= 0)
			nextPage = "user/book/rental_book_ng";
		
		return nextPage;
		
	}
	
	
	
}
