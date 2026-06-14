package list.task.user;

import java.util.Objects;
//- 이메일(아이디로 사용되고, 중복이 없다)
//- 비밀번호
//- 이름
//- 핸드폰 번호

public class User {
	private String email;
	private String pw;
	private String name;
	private String phoneNumber;
	
	public User() {;}

	public User(String email, String pw, String name, String phoneNumber) {
		super();
		this.email = email;
		this.pw = pw;
		this.name = name;
		this.phoneNumber = phoneNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPw() {
		return pw;
	}

	public void setPw(String pw) {
		this.pw = pw;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	@Override
	public String toString() {
		return "User [email=" + email + ", pw=" + pw + ", name=" + name + ", phoneNumber=" + phoneNumber + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		return Objects.equals(email, other.email);
	}
}
