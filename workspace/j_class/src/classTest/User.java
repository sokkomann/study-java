package classTest;

public class User {
	long id;
	String memberName;
	int age;
	int total;
	Exercise[] arExercise;
	
	public User() {;}

	public User(long id, String memberName, int age, Exercise[] arExercise) {
		this.id = id;
		this.memberName = memberName;
		this.age = age;
		this.arExercise = arExercise;
		
		for (int i = 0; i < arExercise.length; i++) {
			total += arExercise[i].calorie;
		}
	}

	
	
	
}
