package classTest;

// 이 화면에서
// 학생의 과목 정보를 입력받은 뒤 총점과 평균을 출력한다.
// 학생의 과목 정보는 생성자로 초기화한다.
// 과목 정보는 점수와 과목명이 있으며, 학생 한 명당 여러 과목 정보를 가지고 있다.
// Student.java, Subject.java
public class ClassTask04 {
   public static void main(String[] args) {
      Subject[] arSubject = {
         new Subject("국어", 30),   
         new Subject("영어", 80),   
         new Subject("수학", 100)   
      };
      
      Student 한동석 = new Student(arSubject);
      
      System.out.println(한동석.total);
      System.out.println(한동석.average);
   }
}
//arSubject[0] → new Subject("국어", 30) 객체
//arSubject[1] → new Subject("영어", 80) 객체
//arSubject[2] → new Subject("수학", 100) 객체
//배열의 각 칸에는 **실제 Subject 객체에 대한 주소(참조값)**가 들어있음
//우리가 arSubject[0].score라고 쓰면 → 첫 번째 Subject 객체의 score를 가져오는 것
