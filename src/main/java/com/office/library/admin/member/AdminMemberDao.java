package com.office.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdminMemberDao {
	
	final private String CLASS_NAME = "[AdminMemberDao] ";
	
	final private JdbcTemplate jdbcTemplate;
	
	@Autowired
	public AdminMemberDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public boolean isAdminMember(String a_m_id) {
		System.out.println(CLASS_NAME.concat("isAdminMember()"));
		
		String sql =  "select count(*) from tbl_admin_member "
					+ "where a_m_id = ?";
		
		int result = 1;
		try {
			result = jdbcTemplate.queryForObject(sql, Integer.class, a_m_id);
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		return result > 0 ? true : false;
		
	}

	public int insertAdminAccount(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("insertAdminAccount()"));
		
		String sql =  "insert into tbl_admin_member("
					+ 	"a_m_id, a_m_pw, a_m_name, a_m_gender, a_m_part, a_m_position, a_m_mail, a_m_phone) "
					+ "values(?, ?, ?, ?, ?, ?, ?, ?)";
		
		int result = -1;
		
		try {
			result = jdbcTemplate.update(sql, 
											adminMemberDto.getA_m_id(), 
											adminMemberDto.getA_m_pw(), 
											adminMemberDto.getA_m_name(), 
											adminMemberDto.getA_m_gender(), 
											adminMemberDto.getA_m_part(), 
											adminMemberDto.getA_m_position(), 
											adminMemberDto.getA_m_mail(), 
											adminMemberDto.getA_m_phone());
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}

		return result;
		
	}

}
