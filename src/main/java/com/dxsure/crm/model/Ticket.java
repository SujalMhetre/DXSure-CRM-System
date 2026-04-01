package com.dxsure.crm.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class Ticket implements Serializable {

	private static final long serialVersionUID = 1L;

	public enum Priority {
		LOW, MEDIUM, HIGH, CRITICAL
	}

	public enum Status {
		OPEN, IN_PROGRESS, RESOLVED, CLOSED
	}

	private int id;
	private String ticketNo;

	private int clientId;
	private String clientName;

	private String subject;
	private String description;

	private Priority priority = Priority.MEDIUM;
	private Status status = Status.OPEN;

	private int assignedTo;
	private String assignedName;

	private int createdBy;
	private Timestamp createdAt;

	public Ticket() {
	}

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getTicketNo() { return ticketNo; }
	public void setTicketNo(String ticketNo) { this.ticketNo = ticketNo; }

	public int getClientId() { return clientId; }
	public void setClientId(int clientId) { this.clientId = clientId; }

	public String getClientName() { return clientName; }
	public void setClientName(String clientName) { this.clientName = clientName; }

	public String getSubject() { return subject; }
	public void setSubject(String subject) { this.subject = subject; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public Priority getPriority() { return priority; }
	public void setPriority(Priority priority) { this.priority = priority; }

	// FIX #2: toUpperCase() ensures DB value 'LOW' maps to Priority.LOW correctly
	public void setPriority(String priority) {
		if (priority != null && !priority.trim().isEmpty()) {
			try {
				this.priority = Priority.valueOf(priority.trim().toUpperCase());
			} catch (IllegalArgumentException e) {
				this.priority = Priority.MEDIUM;
			}
		}
	}

	public Status getStatus() { return status; }
	public void setStatus(Status status) { this.status = status; }
	
	public void setStatus(String status) {
		if (status != null && !status.trim().isEmpty()) {
			try {
				this.status = Status.valueOf(status.trim().toUpperCase());
			} catch (IllegalArgumentException e) {
				this.status = Status.OPEN;
			}
		}
	}

	public int getAssignedTo() { return assignedTo; }
	public void setAssignedTo(int assignedTo) { this.assignedTo = assignedTo; }

	public String getAssignedName() { return assignedName; }
	public void setAssignedName(String assignedName) { this.assignedName = assignedName; }

	public int getCreatedBy() { return createdBy; }
	public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }

	public Timestamp getCreatedAt() { return createdAt; }
	public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

	@Override
	public String toString() {
		return "Ticket{id=" + id + ", ticketNo='" + ticketNo + '\''
				+ ", priority=" + priority + ", status=" + status + '}';
	}
}
