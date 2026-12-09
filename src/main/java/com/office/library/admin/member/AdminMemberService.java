package com.office.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminMemberService {

	@Autowired
	AdminMemberDao adminMemberDao;
	
	final private String CLASS_NAME = "[AdminMemberService] ";
	
	public int createAccountConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		// 아이디 중복 체크
		boolean isMember = adminMemberDao.isAdminMember(adminMemberDto.getA_m_id());
		
		int result = 0;
		
		// 회원 가입
		if (!isMember) {
			result = adminMemberDao.insertAdminAccount(adminMemberDto);
			
			if (result > 0) {
				System.out.println("CREATE ADMIN ACCOUNT SUCCESS!!");
			} else {
				System.out.println("CREATE ADMIN ACCOUNT FAIL!!");
			}
			
		} else {
			System.out.println("ADMIN ACCOUNT ALREADY EXIST!!");
			
		}
		
		return result;
		
	}

}
