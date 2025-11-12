package com.test1;

public class PropFlowRequestDetails {
	private long requestDetailId;
	private long requestId;
	private String fieldName;
	private String oldValue;
	private String newValue;
	private String changeType;
	private String comment;
	private String modifiedBy;
	private String modifiedString;

	public PropFlowRequestDetails() {

	}

	public PropFlowRequestDetails(long requestDetailId, long requestId, String fieldName, String oldValue,
			String newValue, String changeType, String comment, String modifiedBy, String modifiedString) {
		super();
		this.requestDetailId = requestDetailId;
		this.requestId = requestId;
		this.fieldName = fieldName;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.changeType = changeType;
		this.comment = comment;
		this.modifiedBy = modifiedBy;
		this.modifiedString = modifiedString;
	}

	public long getRequestDetailId() {
		return requestDetailId;
	}

	public void setRequestDetailId(long requestDetailId) {
		this.requestDetailId = requestDetailId;
	}

	public long getRequestId() {
		return requestId;
	}

	public void setRequestId(long requestId) {
		this.requestId = requestId;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getOldValue() {
		return oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getChangeType() {
		return changeType;
	}

	public void setChangeType(String changeType) {
		this.changeType = changeType;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedString() {
		return modifiedString;
	}

	public void setModifiedString(String modifiedString) {
		this.modifiedString = modifiedString;
	}

}
