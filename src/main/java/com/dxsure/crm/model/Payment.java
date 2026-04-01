package com.dxsure.crm.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;

public class Payment implements Serializable {

	private static final long serialVersionUID = 1L;

	private int id;

	private String paymentType;

	private int referenceId;
	private String referenceName;

	private BigDecimal amount;
	private Date paymentDate;

	private String paymentMode;

	private String description;

	private int createdBy;

	public Payment() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType != null ? paymentType.toUpperCase() : null;
	}

	public int getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(int referenceId) {
		this.referenceId = referenceId;
	}

	public String getReferenceName() {
		return referenceName;
	}

	public void setReferenceName(String referenceName) {
		this.referenceName = referenceName;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		if (amount != null && amount.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Amount cannot be negative");
		}
		this.amount = amount;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode != null ? paymentMode.toUpperCase() : null;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}

	@Override
	public String toString() {
		return "Payment{id=" + id + ", paymentType='" + paymentType + '\'' + ", referenceId=" + referenceId
				+ ", amount=" + amount + ", paymentDate=" + paymentDate + ", paymentMode='" + paymentMode + '\''
				+ ", createdBy=" + createdBy + '}';
	}
}