package com.office.library.admin.member;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AdminMemberController {

	/*
	 * 회원 가입 양식
	 */
	@RequestMapping("/admin/member/createAccountForm")
	public String createAccountForm() {
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
		
	}
	
	
}
