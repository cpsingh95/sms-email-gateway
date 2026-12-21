package gov.nic.uwp.webservice.pojo;

public class BulkEmailAttachment {
	private String contentType;
	private String to;
	private String cc;
	private String bcc;
	private String subject;
	private String emailBody;
	private byte[] attachment;
	private String attachmentMimeType;
	private String attachmentFileName;
	
	public String getContentType() {
		return contentType;
	}
	public void setContentType(String contentType) {
		this.contentType = contentType;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	public String getBcc() {
		return bcc;
	}
	public void setBcc(String bcc) {
		this.bcc = bcc;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getEmailBody() {
		return emailBody;
	}
	public void setEmailBody(String emailBody) {
		this.emailBody = emailBody;
	}
	public byte[] getAttachment() {
		return attachment;
	}
	public void setAttachment(byte[] attachment) {
		this.attachment = attachment;
	}
	public String getAttachmentMimeType() {
		return attachmentMimeType;
	}
	public void setAttachmentMimeType(String attachmentMimeType) {
		this.attachmentMimeType = attachmentMimeType;
	}
	public String getAttachmentFileName() {
		return attachmentFileName;
	}
	public void setAttachmentFileName(String attachmentFileName) {
		this.attachmentFileName = attachmentFileName;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("BulkEmailAttachment [contentType=");
		builder.append(contentType);
		builder.append(", to=");
		builder.append(to);
		builder.append(", cc=");
		builder.append(cc);
		builder.append(", bcc=");
		builder.append(bcc);
		builder.append(", subject=");
		builder.append(subject);
		builder.append(", emailBody=");
		builder.append(emailBody);
		builder.append(", attachmentMimeType=");
		builder.append(attachmentMimeType);
		builder.append(", attachmentFileName=");
		builder.append(attachmentFileName);
		builder.append("]");
		return builder.toString();
	} 
	
}
