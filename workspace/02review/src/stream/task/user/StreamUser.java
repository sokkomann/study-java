package stream.task.user;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Function;

public class StreamUser {
	
	public static void main(String[] args) {
		User[] arUser = {
			new User("김민중", 28), new User("문진우",25), new User("이중헌",33), new User("장유선",19), new User("손윤이",18)	
		};
		
		ArrayList<User> users = new ArrayList<User>(Arrays.asList(arUser));
//		예제 1 — 20세 이상만 출력(filter + forEach)
		users.stream().filter(they -> they.getAge() >= 20).forEach(System.out::println);
		
//		예제 2 — 나이 10 증가시켜서 출력(map + forEach)
		System.out.println();
		users.stream().map(user -> user.getAge() + 10).forEach(System.out::println);
		
//		예제 3 — 30세 미만만 age만 뽑아서 출력(filter + map + forEach)
		System.out.println();
		users.stream().map(p -> p.getAge()).filter(age -> age < 30).forEach(System.out::println);
		users.stream().filter(p -> p.getAge() < 30).map(a -> a.getAge()).forEach(System.out::println);
		
//		예제 4 — 짝수 나이만 2배로 변환(map + filter + forEach)
		System.out.println();
		StreamMethod streamMethod = new StreamMethod();
		Function<Integer, Integer> dsa = streamMethod::getDoubleAge;
		
		users.stream().map(ddd -> ddd.getAge()).filter(age -> age % 2 == 0).map(age -> age * 2).forEach(System.out::println);
		
		
	}
}	
