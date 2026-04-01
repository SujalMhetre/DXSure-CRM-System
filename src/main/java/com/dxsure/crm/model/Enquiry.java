package com.dxsure.crm.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

public class Enquiry implements Serializable {

	private static final long serialVersionUID = 1L;
	public static final String STATUS_NEW       = "NEW";
	public static final String STATUS_CONTACTED = "CONTACTED";
	public static final String STATUS_FOLLOW_UP = "FOLLOW_UP";
	public static final String STATUS_CLOSED    = "CLOSED";

	private int id;
	private int clientId;
	private String clientName;
	private String subject;
	private String message;
	private Date followUpDate;
	private String status;
	private int createdBy;
	private Timestamp createdAt;

	public Enquiry() {
	}

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public int getClientId() { return clientId; }
	public void setClientId(int clientId) { this.clientId = clientId; }

	public String getClientName() { return clientName; }
	public void setClientName(String clientName) { this.clientName = clientName; }

	public String getSubject() { return subject; }
	public void setSubject(String subject) { this.subject = subject; }

	public String getMessage() { return message; }
	public void setMessage(String message) { this.message = message; }

	public Date getFollowUpDate() { return followUpDate; }
	public void setFollowUpDate(Date followUpDate) { this.followUpDate = followUpDate; }

	public String getStatus() { return status; }

	public void setStatus(String status) {
		this.status = (status != null && !status.trim().isEmpty())
				? status.trim().toUpperCase()
				: STATUS_NEW;
	}

	public int getCreatedBy() { return createdBy; }
	public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }

	public Timestamp getCreatedAt() { return createdAt; }
	public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

	@Override
	public String toString() {
		return "Enquiry{id=" + id + ", clientId=" + clientId + ", subject='" + subject + '\''
				+ ", status='" + status + '\'' + ", followUpDate=" + followUpDate
				+ ", createdBy=" + createdBy + ", createdAt=" + createdAt + '}';
	}
}
