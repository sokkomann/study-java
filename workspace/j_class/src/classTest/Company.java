package classTest;

public class Company {
	   static long seq;	//회원번호 땜에 자동증가하는 시퀀스가 필요
	   long id;			//모든객체가 공유하는 값이라 스태틱
	   
	   String name;
	   int total;
	   double average;
	   
	   Department[] arDepartment;
	   
	//   static 블록
	//   최초 1번만 실행
	   static {
	      seq = 0;
	   }
	   
	//   초기화 블록
	   {
	      id = ++seq;
	   }
	   
	   
	   public Company() {;}


	   public Company(String name, Department[] arDepartment) {
	      this.name = name;
	      this.arDepartment = arDepartment;
	      
	      for (int i = 0; i < arDepartment.length; i++) {
	         total += arDepartment[i].income;
	      }
	      
	      average = (double)total / arDepartment.length;
	   }
	   
	}
