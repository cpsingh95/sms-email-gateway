package gov.nic.uwp.webservice.pojo.model;

public class Message {
	
	private String statusCode;
	private String statusMessage;
	private String referenceNumber;
	
	
	public String getStatusCode() {
		return statusCode;
	}


	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}


	public String getStatusMessage() {
		return statusMessage;
	}


	public void setStatusMessage(String statusMessage) {
		this.statusMessage = statusMessage;
	}


	public String getReferenceNumber() {
		return referenceNumber;
	}


	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}


	@Override
	public String toString() {
		return "Message [statusCode=" + statusCode + ", statusMessage="
				+ statusMessage + ", referenceNumber=" + referenceNumber + "]";
	}
	

	

}
