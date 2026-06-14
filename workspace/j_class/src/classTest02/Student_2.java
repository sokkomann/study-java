package classTest02;

public class Student_2 {
	int totalScore;
	double average;
	Subject_2[] arSub;
	
	public Student_2() {;}

	public Student_2(Subject_2[] arSub) {
		this.arSub = arSub;
		
		for (int i = 0; i < arSub.length; i++) {
			totalScore += arSub[i].subScore;
		}
		average = (double)totalScore / arSub.length;
	}


}
