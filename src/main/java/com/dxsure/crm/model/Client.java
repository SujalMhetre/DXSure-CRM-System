package com.dxsure.crm.model;

import java.io.Serializable;

public class Client implements Serializable {

	private static final long serialVersionUID = 1L;

	public enum Status {
		ACTIVE, INACTIVE, LEAD
	}

	private int id;
	private String companyName;
	private String contactPerson;
	private String email;
	private String phone;
	private String address;
	private String industry;
	private Status status = Status.ACTIVE;

	public Client() {
	}

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getCompanyName() { return companyName; }
	public void setCompanyName(String companyName) { this.companyName = companyName; }

	public String getContactPerson() { return contactPerson; }
	public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }

	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }

	public String getIndustry() { return industry; }
	public void setIndustry(String industry) { this.industry = industry; }

	public Status getStatus() { return status; }

	public void setStatus(Status status) { this.status = status; }

	
	public void setStatus(String status) {
		if (status != null && !status.trim().isEmpty()) {
			try {
				this.status = Status.valueOf(status.trim().toUpperCase());
			} catch (IllegalArgumentException e) {
				this.status = Status.ACTIVE;
			}
		}
	}

	public boolean isActive() { return status == Status.ACTIVE; }

	@Override
	public String toString() {
		return "Client{id=" + id + ", companyName='" + companyName + '\''
				+ ", contactPerson='" + contactPerson + '\'' + ", email='" + email + '\''
				+ ", phone='" + phone + '\'' + ", industry='" + industry + '\''
				+ ", status=" + status + '}';
	}
}
