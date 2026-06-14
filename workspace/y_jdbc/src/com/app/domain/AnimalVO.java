package com.app.domain;

import java.util.Objects;

import com.app.enumeration.AnimalGender;
import com.app.enumeration.Condition;

public class AnimalVO {
	private Long id;
	private String animalName;
	private String animalType;
	private int animalAge;
	private double animalHeight;
	private double animalWeight;
	private Condition animalCondition;
	private AnimalGender animalGender;
	private String createdDatetime;
	private String updatedDatetime;

	public AnimalVO() {;}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAnimalName() {
		return animalName;
	}

	public void setAnimalName(String animalName) {
		this.animalName = animalName;
	}

	public String getAnimalType() {
		return animalType;
	}

	public void setAnimalType(String animalType) {
		this.animalType = animalType;
	}

	public int getAnimalAge() {
		return animalAge;
	}

	public void setAnimalAge(int animalAge) {
		this.animalAge = animalAge;
	}

	public double getAnimalHeight() {
		return animalHeight;
	}

	public void setAnimalHeight(double animalHeight) {
		this.animalHeight = animalHeight;
	}

	public double getAnimalWeight() {
		return animalWeight;
	}

	public void setAnimalWeight(double animalWeight) {
		this.animalWeight = animalWeight;
	}

	public AnimalGender getAnimalGender() {
		return animalGender;
	}

	public void setAnimalGender(String animalGender) {
		this.animalGender = AnimalGender.getEnum(animalGender);
	}
	
	public void setAnimalGender(AnimalGender animalGender) {
	      this.animalGender = animalGender;
	   }
	
	public Condition getAnimalCondition() {
		return animalCondition;
	}
	
	public void setAnimalCondition(String animalCondition) {
		this.animalCondition = Condition.getEnum(animalCondition);
	}
	
	public void setAnimalCondition(Condition animalCondition) {
	      this.animalCondition = animalCondition;
	   }

	public String getCreatedDatetime() {
		return createdDatetime;
	}

	public void setCreatedDatetime(String createdDatetime) {
		this.createdDatetime = createdDatetime;
	}

	public String getUpdatedDatetime() {
		return updatedDatetime;
	}

	public void setUpdatedDatetime(String updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}

	@Override
	public String toString() {
		return "AnimalVO [id=" + id + ", animalName=" + animalName + ", animalType=" + animalType + ", animalAge="
				+ animalAge + ", animalHeight=" + animalHeight + ", animalWeight=" + animalWeight + ", animalCondition="
				+ animalCondition + ", animalGender=" + animalGender + ", createdDatetime=" + createdDatetime
				+ ", updatedDatetime=" + updatedDatetime + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AnimalVO other = (AnimalVO) obj;
		return Objects.equals(id, other.id);
	}
}
