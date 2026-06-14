package com.app.domain;

import java.util.Objects;

public class RegistrationVO {
//	   id bigint unsigned auto_increment primary key,
//	   car_id bigint unsigned not null,
//	   owner_id bigint unsigned not null,
	private Long id;
	private Long carId;
	private Long ownerId;
	
	public RegistrationVO() {;}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getCarId() {
		return carId;
	}

	public void setCarId(Long carId) {
		this.carId = carId;
	}

	public Long getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
	}

	@Override
	public String toString() {
		return "RegistrationVO [id=" + id + ", carId=" + carId + ", ownerId=" + ownerId + "]";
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
		RegistrationVO other = (RegistrationVO) obj;
		return Objects.equals(id, other.id);
	}
}
