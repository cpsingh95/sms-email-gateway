package gov.nic.uwp.webservice.pojo;
import java.util.List;

public class BulkEmailUserAttachModel {

	
	private String accessKey;
	private String dataSourceAgencyName;
	private String contentType;
	private String to;
	private String cc;
	private String bcc;
	private String subject;
	private String emailBody;
	
	private String from;
		
	private List<AttachmentModel> attachments;

    public List<AttachmentModel> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<AttachmentModel> attachments) {
        this.attachments = attachments;
    }
	
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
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
	public String getAccessKey() {
		return accessKey;
	}
	public void setAccessKey(String accessKey) {
		this.accessKey = accessKey;
	}
	public String getDataSourceAgencyName() {
		return dataSourceAgencyName;
	}
	public void setDataSourceAgencyName(String dataSourceAgencyName) {
		this.dataSourceAgencyName = dataSourceAgencyName;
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
	@Override
	public String toString() {
		return "BulkEmailUserAttachModel [accessKey=" + accessKey
				+ ", dataSourceAgencyName=" + dataSourceAgencyName
				+ ", contentType=" + contentType + ", to=" + to + ", cc=" + cc + ", from=" + from
				+ ", bcc=" + bcc + ", subject=" + subject + ", emailBody="
				+ emailBody + "]";
	}
	

	
	

}
