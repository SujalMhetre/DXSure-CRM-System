package com.dxsure.crm.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;

public class PettyCash implements Serializable {

	private static final long serialVersionUID = 1L;

	private int id;
	private String category; 
	private String description;
	private BigDecimal amount;
	private Date expenseDate;
	private int createdBy;

	public PettyCash() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category != null ? category.toUpperCase() : null;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public Date getExpenseDate() {
		return expenseDate;
	}

	public void setExpenseDate(Date expenseDate) {
		this.expenseDate = expenseDate;
	}

	public int getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}

	@Override
	public String toString() {
		return "PettyCash{id=" + id + ", category='" + category + '\'' + ", amount=" + amount + ", expenseDate="
				+ expenseDate + ", createdBy=" + createdBy + '}';
	}
}