package com.office.member;

public class MemberDto {
	
	
	String uId;
	String uPw;
	String uMail;
	String uPhone;
	
	public void memberDto(String uId, String uPw, String uMail, String uPhone) {
		
		this.uId = uId;
		this.uPw = uPw;
		this.uMail = uMail;
		this.uPhone = uPhone;
	}
	
}
