package com.office.member;

import java.util.ArrayList;
import java.util.Scanner;

public class MemberService {
	
	ArrayList<MemberDto> memberDB = new ArrayList<MemberDto>();
	
	
	public void userSignUp(Scanner scanner) {
		System.out.println("아이디를 입력해주세요.");
		String uId = scanner.nextLine();
		
		System.out.println("비밀번호를 입력해주세요.");
		String uPw = scanner.nextLine();
		
		System.out.println("메일을 입력해주세요.");
		String uMail = scanner.nextLine();
		
		System.out.println("핸드폰번호를 입력해주세요.");
		String uPhone = scanner.nextLine();
		
		MemberDto memberDto = new MemberDto();
		memberDto.memberDto(uId, uPw, uMail, uPhone);
		
		
		memberDB.add(memberDto);
		
		
		System.out.println("회원가입 완료!");
		
	}
	
	public void userSignIn(Scanner scanner) {
		
		System.out.println("아이디를 입력해주세요.");
		String uId = scanner.nextLine();
		
		for (MemberDto memberDto : memberDB) {
			
			if(memberDto.uId.equals(uId)) {
				
				System.out.println("비밀번호를 입력해주세요.");
				String uPw = scanner.nextLine();
				
				if(memberDto.uPw.equals(uPw)) {
					System.out.println("로그인 성공!");
				} else {
					System.out.println("잘못된 비밀번호입니다.");
				}
				return;
			}
			System.out.println("입력하신 ID정보가 없습니다.");
		}
	}
	
	public void memberList(Scanner scanner) {
		
		System.out.println("비밀번호를 입력해주세요.");
		String uPw = scanner.nextLine();
		
		boolean pwCheck = false;

		for (MemberDto memberDto : memberDB) {
			if(memberDto.uPw.equals(uPw)) {
				pwCheck = true;
				break;
			}
				
		} if(pwCheck) {
				
				for(MemberDto member :memberDB) {
					
					System.out.println("ID: " + member.uId);
					System.out.println("MAIL: " + member.uMail);
					System.out.println("PHONE: " + member.uPhone);	
				}
				
			} else {
				System.out.println("잘못된 비밀번호입니다.");
			}
	}
	
	public void modify(Scanner scanner) {
		
		System.out.println("아이디를 입력해주세요.");
		String uId = scanner.nextLine();
		
		for(MemberDto memberDto : memberDB) {
			
			if(memberDto.uId.equals(uId)) {
				
				System.out.println("새로운 비밀번호를 입력해주세요.");
				String uPw = scanner.nextLine();
				System.out.println("새로운 메일를 입력해주세요.");
				String uMail = scanner.nextLine();
				System.out.println("새로운 휴대폰번호를 입력해주세요.");
				String uPhone = scanner.nextLine();
				
			memberDto.memberDto(uId, uPw, uMail, uPhone);
			
			System.out.println("회원정보 수정 완료!");
			
			return;
			}
		}
		
	}
}


