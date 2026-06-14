//package com.app.templates;
//
//import com.app.domain.MemberVO;
//import com.app.enumeration.Gender;
//import com.app.repository.MemberDAO;
////	자바 객체와 DB 행은 연결돼 있지 않다
//public class MemberView {
//	public static void main(String[] args) {
//		MemberDAO memberDAO = new MemberDAO();
//		MemberVO memberVO = new MemberVO();
//		MemberVO member2VO = new MemberVO();
//		
//      memberVO.setId(1L);
//      memberVO.setMemberEmail("hds1234@gmail.com");
//      memberVO.setMemberPassword("5555");
//      memberVO.setMemberName("한동석");
//      memberVO.setMemberAge(40);
//      memberVO.setMemberGender(Gender.WOMAN);
//		member2VO.setMemberEmail("sokkomann@naver.com");
//		member2VO.setMemberPassword("63543");
//		member2VO.setMemberName("김민중");
//		member2VO.setMemberGender(Gender.MAN);
////		
////		memberDAO.save(member2VO);
////      
////      memberDAO.save(memberVO);
////
//		memberVO.setMemberName("한동석");
//      
//		memberDAO.setMember(memberVO);
////
////      memberDAO.delete(1L);
////
////      memberDAO.setStatus(2L);
////
////      MemberVO member = memberDAO.findById(2L).orElse(new MemberVO());
////      System.out.println(member);
////
//      memberDAO.findAll().forEach(System.out::println);
//	}
//}

package com.app.templates;

import com.app.domain.MemberFileVO;
import com.app.domain.MemberVO;
import com.app.enumeration.Gender;
import com.app.repository.MemberDAO;

public class MemberView {
   public static void main(String[] args) {
      MemberDAO memberDAO = new MemberDAO();
      MemberVO memberVO = new MemberVO();
      MemberFileVO memberFileVO = new MemberFileVO();
      
//      memberVO.setId(1L);
      memberVO.setMemberEmail("test12@gmail.com");
      memberVO.setMemberPassword("1234");
      memberVO.setMemberName("test");
      memberVO.setMemberAge(3);
      memberVO.setMemberGender(Gender.NONE);
//      
//      memberDAO.save(memberVO);
      
      memberFileVO.setFilePath("/user/ubuntu/upload/test.txt");
      memberDAO.save(memberVO, memberFileVO);
      
//      memberVO.setMemberName("홍길동");
//      
//      memberDAO.setMember(memberVO);
      
//      memberDAO.delete(1L);
      
//      memberDAO.setStatus(2L);
      
//      MemberVO member = memberDAO.findById(2L).orElse(new MemberVO());
//      System.out.println(member);
      
//      memberDAO.findAll().forEach(System.out::println);
   }
}
