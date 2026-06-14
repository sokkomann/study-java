package com.app.templates;

import com.app.domain.CarVO;
import com.app.enumeration.Status;
import com.app.repository.CarDAO;

public class CarView {
	public static void main(String[] args) {
		CarDAO carDAO = new CarDAO();
		CarVO car1 = new CarVO();
		car1.setCarBrand("현대");
		car1.setCarModel("아반떼");
		car1.setCarPrice(1800);
		car1.setCarStatus(Status.ENABLE);

		CarVO car2 = new CarVO();
		car2.setCarBrand("기아");
		car2.setCarModel("K5");
		car2.setCarPrice(2300);
		car2.setCarStatus(Status.ENABLE);

		CarVO car3 = new CarVO();
		car3.setCarBrand("쉐보레");
		car3.setCarModel("말리부");
		car3.setCarPrice(2500);
		car3.setCarStatus(Status.ENABLE);

		CarVO car4 = new CarVO();
		car4.setCarBrand("BMW");
		car4.setCarModel("320i");
		car4.setCarPrice(4500);
		car4.setCarStatus(Status.ENABLE);

		CarVO car5 = new CarVO();
		car5.setCarBrand("벤츠");
		car5.setCarModel("C200");
		car5.setCarPrice(4800);
		car5.setCarStatus(Status.ENABLE);

		carDAO.save(car1);
		carDAO.save(car2);
		carDAO.save(car3);
		carDAO.save(car4);
		carDAO.save(car5);
		
		
	}
}
