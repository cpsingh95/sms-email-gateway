package gov.nic.uwp.webservice.services.Impl;

import gov.nic.uwp.webservice.manager.SmsEmailRequestProcessorManager;
import gov.nic.uwp.webservice.pojo.BulkEmailModel;
import gov.nic.uwp.webservice.pojo.BulkEmailModelUser;
import gov.nic.uwp.webservice.pojo.BulkEmailUserAttachModel;
import gov.nic.uwp.webservice.pojo.DraftMails;
import gov.nic.uwp.webservice.pojo.DraftSms;
import gov.nic.uwp.webservice.pojo.EmailModel;
import gov.nic.uwp.webservice.pojo.SmsModel;
import gov.nic.uwp.webservice.services.SmsEmailRequestProcessorService;
import gov.nic.uwp.webservice.util.EmailGateWayService;
import gov.nic.uwp.webservice.util.SMSUtil;

import org.springframework.beans.factory.annotation.Autowired;
public class SmsEmailRequestProcessorServiceImpl implements SmsEmailRequestProcessorService{
	
	@Autowired
	private SmsEmailRequestProcessorManager smsEmailRequestProcessorManager;
	
	@Autowired
	private EmailGateWayService emailGateWayService;
	

	public EmailGateWayService getEmailGateWayService() {
		return emailGateWayService;
	}

	public void setEmailGateWayService(EmailGateWayService emailGateWayService) {
		this.emailGateWayService = emailGateWayService;
	}


	public SmsEmailRequestProcessorManager getSmsEmailRequestProcessorManager() {
		return smsEmailRequestProcessorManager;
	}


	public void setSmsEmailRequestProcessorManager(
			SmsEmailRequestProcessorManager smsEmailRequestProcessorManager) {
		this.smsEmailRequestProcessorManager = smsEmailRequestProcessorManager;
	}


	@Override
	public Integer saveSmsRequestToProcessQueue(DraftSms draftSms) {
		return smsEmailRequestProcessorManager.saveSmsRequestToProcessQueueInDataBase(draftSms);
	}


	@Override
	public Integer saveEmailRequestToProcessQueue(DraftMails draftMails) {
		return smsEmailRequestProcessorManager.saveEmailRequestToProcessQueueInDataBase(draftMails);
	}


	@Override
	public boolean sendbulkEmailRequestToeMailServer(BulkEmailModel bulkEmailModel) {

		return emailGateWayService.sendEmailAsHtmlContent(
				bulkEmailModel.getTo(),
				bulkEmailModel.getCc(),
				bulkEmailModel.getBcc(),
				bulkEmailModel.getSubject(),
				bulkEmailModel.getEmailBody(),
				bulkEmailModel.getContentType()
				);
	}
	
	@Override
	public boolean sendOtpEmailRequestToeMailServer(EmailModel emailModel) {

		return emailGateWayService.sendOtpEmail(
				emailModel.getEmailId(),
				emailModel.getSubject(),
				emailModel.getEmailBody()
				
				);
	}

	@Override
	public String sendSmsInstantly(SmsModel smsModel) {
		/*there is no acknowledgement from gateway so we can't send return type but if error comes it may*/
		if(smsModel.getDltTemplateId()!=null)
		return SMSUtil.sendOTP(smsModel.getMobileNumber(), smsModel.getMessageBody(),smsModel.getDltTemplateId(),smsModel.getDataSourceAgencyName());
		//return SMSUtil.sendOTP(smsModel.getMobileNumber(), smsModel.getMessageBody());
		return "NO_DLT_Template_Id";
		
	}

	@Override
	public boolean sendbulkEmailRequestToeMailServer(BulkEmailModel bulkEmailModel, byte[] attachment,String fileType,String fileName) {
		return emailGateWayService.sendEmailAsHtmlContent(
				bulkEmailModel.getTo(),
				bulkEmailModel.getCc(),
				bulkEmailModel.getBcc(),
				bulkEmailModel.getSubject(),
				bulkEmailModel.getEmailBody(),
				bulkEmailModel.getContentType(),attachment,fileType,fileName
				);
	}

	@Override
	public String sendSmsInstantly(SmsModel smsModel, int hindi) {
		
		System.out.println(smsModel.getMobileNumber()+"=========================================================hindi"+hindi);
		if(smsModel.getDltTemplateId()!=null)
		return SMSUtil.sendMessage(smsModel.getMobileNumber(), smsModel.getMessageBody(),hindi,smsModel.getDltTemplateId());
		return "NO_DLT_Template_Id";
	}

	
	@Override
	public boolean sendbulkEmailRequestToeMailServer(BulkEmailModelUser bulkEmailModel) {

		return emailGateWayService.sendEmailAsHtmlContent(
				bulkEmailModel.getFrom(),
				bulkEmailModel.getTo(),
				bulkEmailModel.getCc(),
				bulkEmailModel.getBcc(),
				bulkEmailModel.getSubject(),
				bulkEmailModel.getEmailBody(),
				bulkEmailModel.getContentType()
				);
	}
	
	
	@Override
	public boolean sendbulkEmailRequestToeMailServer(BulkEmailUserAttachModel bulkEmailModel) {

		return emailGateWayService.sendEmailAsHtmlContent(
				bulkEmailModel.getFrom(),
				bulkEmailModel.getTo(),
				bulkEmailModel.getCc(),
				bulkEmailModel.getBcc(),
				bulkEmailModel.getSubject(),
				bulkEmailModel.getEmailBody(),
				bulkEmailModel.getContentType(),
				bulkEmailModel.getAttachments()
				);
	}

}
