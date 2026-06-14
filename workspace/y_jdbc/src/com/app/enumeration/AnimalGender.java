package com.app.enumeration;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum AnimalGender {
	MALE("male"), FEMALE("female");
	
	private final String gender;
	private static final Map<String, AnimalGender> ANIMAL_GENDER_MAP = Stream.of(AnimalGender.values())
			.collect(Collectors.toMap(AnimalGender::getGender, Function.identity()));
	
	private AnimalGender(String gender) {
		this.gender = gender;
	}

	public String getGender() {
		return gender;
	}
	
	@Override
	public String toString() {
		return gender;
	}
	public static AnimalGender getEnum(String gender) {
		return ANIMAL_GENDER_MAP.get(gender);
	}
}
