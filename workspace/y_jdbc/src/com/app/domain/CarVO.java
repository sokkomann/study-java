package com.app.domain;

import java.util.Objects;

import com.app.enumeration.Status;

public class CarVO {
	private Long id;
	private String carBrand;
	private String carModel;
	private long carPrice;
	private Status carStatus;
	private String createdDate;
	private String updatedDate;
	
	public CarVO() {;}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCarBrand() {
		return carBrand;
	}

	public void setCarBrand(String carBrand) {
		this.carBrand = carBrand;
	}

	public String getCarModel() {
		return carModel;
	}

	public void setCarModel(String carModel) {
		this.carModel = carModel;
	}

	public long getCarPrice() {
		return carPrice;
	}

	public void setCarPrice(long carPrice) {
		this.carPrice = carPrice;
	}

	public Status getCarStatus() {
		return carStatus;
	}

	public void setCarStatus(String carStatus) {
		this.carStatus = Status.getEnum(carStatus);
	}
	
	public void setCarStatus(Status carStatus) {
		this.carStatus = carStatus;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(String updatedDate) {
		this.updatedDate = updatedDate;
	}

	@Override
	public String toString() {
		return "CarVO [id=" + id + ", carBrand=" + carBrand + ", carModel=" + carModel + ", carPrice=" + carPrice
				+ ", carStatus=" + carStatus + ", createdDate=" + createdDate + ", updatedDate=" + updatedDate + "]";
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
		CarVO other = (CarVO) obj;
		return Objects.equals(id, other.id);
	}
}
