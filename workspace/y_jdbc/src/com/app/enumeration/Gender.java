package com.app.enumeration;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum Gender {
	// enum 은 원래 Enum<E extends Enum<?>> 상속받은 class이다.
	// 컴파일되면 아래와 같이 필드에 할당된다.
	// 상수만 관리하는 객체이며, 직접 작성해야하는 문자열들을 상수화하여서 컴파일 단계에 오타를 방지할수있다.
	// MemberGender는 enum 이라는 클래스를 상속받은 클래스임 매번 상속하기 귀찮으니까 아예 enum 을 만들어버린거임
//  public static final MemberGender MAN = new MemberGender("남");
//  public static final MemberGender WOMAN = new MemberGender("여");
//  public static final MemberGender NONE = new MemberGender("선택안함");
	MAN("남"), WOMAN("여"), NONE("선택안함"); // 생성자임

	private final String value;
	private static final Map<String, Gender> MEMBER_GENDER_MAP = Stream.of(Gender.values())
			.collect(Collectors.toMap(Gender::getValue, Function.identity()));

	private Gender(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}

	@Override
	public String toString() {
		return value;
	}

	public static Gender getEnum(String value) {
		return MEMBER_GENDER_MAP.get(value);
	}

}
