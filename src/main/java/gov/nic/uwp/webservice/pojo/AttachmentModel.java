package gov.nic.uwp.webservice.pojo;
import java.io.Serializable;

public class AttachmentModel {
	
	private String fileName;
	    private String contentType;
	    private String fileContent; // Base64 encoded

	    public String getFileName() {
	        return fileName;
	    }

	    public void setFileName(String fileName) {
	        this.fileName = fileName;
	    }

	    public String getContentType() {
	        return contentType;
	    }

	    public void setContentType(String contentType) {
	        this.contentType = contentType;
	    }

	    public String getFileContent() {
	        return fileContent;
	    }

	    public void setFileContent(String fileContent) {
	        this.fileContent = fileContent;
	    }
	    
}
