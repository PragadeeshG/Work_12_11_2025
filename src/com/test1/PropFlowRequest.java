package com.test1;

public class PropFlowRequest {
	private long requestId;
	private long flowId;
	private String requestedBy;
	private String requestedString;
	private String requestType;
	private String approvalStatus;
	private String approvedBy;
	private String approvedString;
	private String remarks;

	public PropFlowRequest() {

	}

	public PropFlowRequest(long requestId, long flowId, String requestedBy, String requestedString, String requestType,
			String approvalStatus, String approvedBy, String approvedString, String remarks) {
		super();
		this.requestId = requestId;
		this.flowId = flowId;
		this.requestedBy = requestedBy;
		this.requestedString = requestedString;
		this.requestType = requestType;
		this.approvalStatus = approvalStatus;
		this.approvedBy = approvedBy;
		this.approvedString = approvedString;
		this.remarks = remarks;
	}

	public long getRequestId() {
		return requestId;
	}

	public void setRequestId(long requestId) {
		this.requestId = requestId;
	}

	public long getFlowId() {
		return flowId;
	}

	public void setFlowId(long flowId) {
		this.flowId = flowId;
	}

	public String getRequestedBy() {
		return requestedBy;
	}

	public void setRequestedBy(String requestedBy) {
		this.requestedBy = requestedBy;
	}

	public String getRequestedString() {
		return requestedString;
	}

	public void setRequestedString(String requestedString) {
		this.requestedString = requestedString;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedString() {
		return approvedString;
	}

	public void setApprovedString(String approvedString) {
		this.approvedString = approvedString;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
