package com.app.templates;

import com.app.domain.AnimalVO;
import com.app.enumeration.AnimalGender;
import com.app.enumeration.Condition;
import com.app.repository.AnimalDAO;

public class AnimalView {
	public static void main(String[] args) {
		AnimalDAO animalDAO = new AnimalDAO();
		
		AnimalVO animal1 = new AnimalVO();
		animal1.setAnimalAge(5);
		animal1.setAnimalGender(AnimalGender.MALE);
		animal1.setAnimalHeight(65.7);
		animal1.setAnimalWeight(15.5);
		animal1.setId(1L);
		animal1.setAnimalName("김망고");
		animal1.setAnimalType("펭귄");
//		animalDAO.save(animal1);
		
		AnimalVO animal2 = new AnimalVO();
		animal2.setAnimalName("참깨");
		animal2.setAnimalAge(6);
		animal2.setAnimalHeight(133.6);
		animal2.setAnimalWeight(68.3);
		animal2.setAnimalType("개");
		
//		animalDAO.save(animal2);
		
		animal1.setAnimalAge(7);
		animal1.setAnimalGender(AnimalGender.FEMALE);
		animal1.setAnimalCondition(Condition.DEAD);
		animalDAO.setAnimal(animal1);
		
	}
}
