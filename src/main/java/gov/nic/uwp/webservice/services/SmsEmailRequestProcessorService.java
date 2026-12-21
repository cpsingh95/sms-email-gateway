package gov.nic.uwp.webservice.services;

import gov.nic.uwp.webservice.pojo.BulkEmailModel;
import gov.nic.uwp.webservice.pojo.BulkEmailModelUser;
import gov.nic.uwp.webservice.pojo.BulkEmailUserAttachModel;
import gov.nic.uwp.webservice.pojo.DraftMails;
import gov.nic.uwp.webservice.pojo.DraftSms;
import gov.nic.uwp.webservice.pojo.EmailModel;
import gov.nic.uwp.webservice.pojo.SmsModel;


public interface SmsEmailRequestProcessorService {
	
	public Integer saveSmsRequestToProcessQueue(DraftSms draftSms);
	public String sendSmsInstantly(SmsModel smsModel);
	public String sendSmsInstantly(SmsModel smsModel,int hindi);
	public Integer saveEmailRequestToProcessQueue(DraftMails draftMails);
	public boolean sendbulkEmailRequestToeMailServer(BulkEmailModel bulkEmailModel);
	boolean sendbulkEmailRequestToeMailServer(BulkEmailModel bulkEmailModel, byte[] attachment, String fileType,String fileName);
	public boolean sendOtpEmailRequestToeMailServer(EmailModel emailModel);
	
	public boolean sendbulkEmailRequestToeMailServer(BulkEmailModelUser bulkEmailModel);
	public boolean sendbulkEmailRequestToeMailServer(BulkEmailUserAttachModel bulkEmailModel);
	
}
