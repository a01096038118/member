package com.office.member;

import java.util.Scanner;

public class MemberClass {
	public void userMember() {
		

		Scanner scanner = new Scanner(System.in);
		MemberService memberService = new MemberService();
		
		
		boolean systemFlag = true;
		
		final int SIGN_UP		= 1;
		final int SIGN_IN		= 2;
		final int MEMBERLIST	= 3;
		final int MODIFY		= 4;
		final int SIGN_OUT		= 5;
		final int SYSTEM_OUT	= 6;
		
		
		while(systemFlag) {
			System.out.println("1.회원가입	   2.로그인   3.회원목록 조회   4.회원정보 수정   5.로그아웃   6.종료");
			
			int selectedNumber = scanner.nextInt();
			scanner.nextLine();
			
			
			switch(selectedNumber) {
			
			case SIGN_UP:
				
				memberService.userSignUp(scanner);
				break;
				
			case SIGN_IN:
				
				memberService.userSignIn(scanner);
				
				break;
				
			case MEMBERLIST:
				memberService.memberList(scanner);
				break;
				
			case MODIFY:
				
				break;
				
			case SIGN_OUT:
				
				break;
				
			case SYSTEM_OUT:
				
				systemFlag = false;
				System.out.println("시스템을 종료합니다.");
				
				break;
			}
		}
		scanner.close();
	}
}
