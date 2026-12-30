package com.office.library.user.member;

import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserMemberServiceImpl implements UserMemberService {

	final private String CLASS_NAME = "[UserMemberService] ";
	
	final private UserMemberDao userMemberDao;
	final private PasswordEncoder passwordEncoder;
	final private JavaMailSenderImpl javaMailSenderImpl;
	
	// 생성자 주입 방식
	// @Autowired
	public UserMemberServiceImpl(
			UserMemberDao userMemberDao, 
			PasswordEncoder passwordEncoder, 
			JavaMailSenderImpl javaMailSenderImpl
			) {
		this.userMemberDao = userMemberDao;
		this.passwordEncoder = passwordEncoder;
		this.javaMailSenderImpl = javaMailSenderImpl;
		
	}

	@Override
	public int createAccountConfirm(UserMemberDto userMemberDto) {
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		// 1. ID 중복 체크
		boolean isMember = userMemberDao.isUserMember(userMemberDto.getU_m_id());
		
		// 2. 회원 가입
		if (!isMember) {
			String encodedPassword = passwordEncoder.encode(userMemberDto.getU_m_pw());
			userMemberDto.setU_m_pw(encodedPassword);
			int result = userMemberDao.insertNewMember(userMemberDto);
			
			if (result > 0) {
				return USER_ACCOUNT_CREATE_SUCCESS;
				
			} else {
				return USER_ACCOUNT_CREATE_FAIL;
				
			}
			
		} else {
			return USER_ACCOUNT_ALREADY_EXIST;
			
		}
		
	}

	@Override
	public String loginConfirm(UserMemberDto userMemberDto) {
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		UserMemberDto selectedUserMemberDto =
				userMemberDao.selectUserByUMId(userMemberDto.getU_m_id());
		
		if (selectedUserMemberDto != null) {
			
			if(!passwordEncoder.matches(userMemberDto.getU_m_pw(), selectedUserMemberDto.getU_m_pw())) {
				System.out.println(CLASS_NAME.concat("SIGN IN FAIL!!"));
				
				return null;
				
			} else {
				System.out.println(CLASS_NAME.concat("SIGN IN SUCCESS!!"));
				
				return selectedUserMemberDto.getU_m_id();
				
			}
			
		} else {
			System.out.println(CLASS_NAME.concat("SIGN IN FAIL!!"));
			
			return null;
			
		}
		
	}

	@Override
	public int getUserMemberNo(String u_m_id) {
		System.out.println(CLASS_NAME.concat("getUserMemberNo()"));
		
		UserMemberDto selectedUserMemberDto =
				userMemberDao.selectUserByUMId(u_m_id);
		
		return selectedUserMemberDto.getU_m_no();
		
	}
	
}







