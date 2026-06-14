package classTest;

public class Student {
   int total;
   double average;
   Subject[] arSubject;
   
   public Student() {;}

   public Student(Subject[] arSubject) {
      this.arSubject = arSubject;
      
      for (int i = 0; i < arSubject.length; i++) {
         total += arSubject[i].score;
      }
      
      average = (double)total / arSubject.length; 
   }
   
}
//arSubject[0] → new Subject("국어", 30) 객체
//arSubject[1] → new Subject("영어", 80) 객체
//arSubject[2] → new Subject("수학", 100) 객체
//배열의 각 칸에는 **실제 Subject 객체에 대한 주소(참조값)**가 들어있음
//우리가 arSubject[0].score라고 쓰면 → 첫 번째 Subject 객체의 score를 가져오는 것