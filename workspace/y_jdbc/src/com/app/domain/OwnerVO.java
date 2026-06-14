package com.app.domain;

import java.util.Objects;

import com.app.enumeration.Gender;

public class OwnerVO {
	private Long id;
	private String ownerName;
	private String ownerPhone;
	private Gender ownerGender;
	
	public OwnerVO() {;}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getOwnerPhone() {
		return ownerPhone;
	}

	public void setOwnerPhone(String ownerPhone) {
		this.ownerPhone = ownerPhone;
	}

	public Gender getOwnerGender() {
		return ownerGender;
	}

	public void setOwnerGender(Gender ownerGender) {
		this.ownerGender = ownerGender;
	}

	@Override
	public String toString() {
		return "OwnerVO [id=" + id + ", ownerName=" + ownerName + ", ownerPhone=" + ownerPhone + ", ownerGender="
				+ ownerGender + "]";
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
		OwnerVO other = (OwnerVO) obj;
		return Objects.equals(id, other.id);
	}
}
