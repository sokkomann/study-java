package list.task.user;

public class UserView {
	public static void main(String[] args) {
		
		UserService userService = new UserService();
		
		User user1 = new User("sokkomann@naver.com", "dkssud", "김민중", "01085638998");
		User user2 = new User("sokkomann@naver.com", "dsa", "김민중", "01085638998");
		
		userService.checkEmail("sokkomann@naver.com");
		
		
	}
}