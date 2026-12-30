package com.office.library.book.user;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.office.library.book.BookDto;

import lombok.RequiredArgsConstructor;

//@Repository("user.BookDao")
@Repository
@RequiredArgsConstructor
public class BookDao {

	final private String CLASS_NAME = "[BookDao] ";
	
	final private JdbcTemplate jdbcTemplate;

	public List<BookDto> selectBooksBySearch(String b_name) {
		System.out.println(CLASS_NAME.concat("selectBooksBySearch()"));
		
		String sql =  "select * from "
					+ "tbl_book "
					+ "where b_name like ? "
					+ "order by b_no desc";
		
		List<BookDto> bookDtos = null;
		
		try {
			
			bookDtos = jdbcTemplate.query(sql, 
										     BeanPropertyRowMapper.newInstance(BookDto.class), 
											 "%" + b_name + "%");
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return bookDtos;
		
	}

	public BookDto selectBookByBNo(int b_no) {
		System.out.println(CLASS_NAME.concat("selectBookByBNo()"));
		
		String sql =  "select * from tbl_book "
					+ "where b_no = ?";
		
		List<BookDto> bookDtos = null;
		
		try {
			
			RowMapper<BookDto> rowMapper = BeanPropertyRowMapper.newInstance(BookDto.class);
			bookDtos = jdbcTemplate.query(sql, rowMapper, b_no);
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return bookDtos.size() > 0 ? bookDtos.get(0) : null;
		
	}

	public int insertRentalBook(int b_no, int u_m_no) {
		System.out.println(CLASS_NAME.concat("insertRentalBook()"));
		
		String sql = "";
		
		int result = -1;
		
		try {
			
			result = jdbcTemplate.update(null);
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return result;
		
	}
	
}
