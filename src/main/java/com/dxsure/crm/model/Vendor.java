package com.dxsure.crm.model;

import java.io.Serializable;

public class Vendor implements Serializable {

	private static final long serialVersionUID = 1L;

	public enum VendorType {
		SUPPLIER, SERVICE_PROVIDER
	}

	public enum Status {
		ACTIVE, INACTIVE
	}

	private int id;
	private String vendorName;
	private String contactPerson;
	private String email;
	private String phone;
	private VendorType vendorType;
	private String address;
	private Status status = Status.ACTIVE;

	public Vendor() {
	}

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getVendorName() { return vendorName; }
	public void setVendorName(String vendorName) { this.vendorName = vendorName; }

	public String getContactPerson() { return contactPerson; }
	public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }

	public VendorType getVendorType() { return vendorType; }
	public void setVendorType(VendorType vendorType) { this.vendorType = vendorType; }

	public void setVendorType(String vendorType) {
		if (vendorType != null && !vendorType.trim().isEmpty()) {
			try {
				this.vendorType = VendorType.valueOf(vendorType.trim().toUpperCase());
			} catch (IllegalArgumentException e) {
				this.vendorType = null;
			}
		}
	}

	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }

	public Status getStatus() { return status; }
	public void setStatus(Status status) { this.status = status; }

	// FIX #3: Guard against null/empty and case mismatch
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
		return "Vendor{id=" + id + ", vendorName='" + vendorName + '\''
				+ ", contactPerson='" + contactPerson + '\'' + ", email='" + email + '\''
				+ ", phone='" + phone + '\'' + ", vendorType=" + vendorType
				+ ", status=" + status + '}';
	}
}
