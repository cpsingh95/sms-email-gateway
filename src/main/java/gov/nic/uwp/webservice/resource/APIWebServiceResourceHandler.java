/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Feb 23, 2016
 * @FileName APIWebServiceResourceHandler.java
 * @ProjectFullName Shram Suvidha Data Sharing System
 * @ProjectName SSDS
 * @LeagalInfo  Copyright 2015 Shram Suvidha - Unified Portal for Labour and Employment  All Rights Reserved.
 * @Redistribution Redistribution and use in source and binary forms, with or without modification, are NOT permitted.
 */

package gov.nic.uwp.webservice.resource;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

import org.apache.commons.io.IOUtils;
import org.apache.log4j.Logger;
import org.glassfish.jersey.media.multipart.FormDataBodyPart;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.glassfish.jersey.process.internal.RequestScoped;
import org.springframework.beans.factory.annotation.Autowired;

import gov.nic.uwp.webservice.exception.GenericConstraintViolationException;
import gov.nic.uwp.webservice.interfaces.ApplicationConstants;
import gov.nic.uwp.webservice.pojo.BulkEmailAttachment;
import gov.nic.uwp.webservice.pojo.BulkEmailModel;
import gov.nic.uwp.webservice.pojo.BulkEmailModelUser;
import gov.nic.uwp.webservice.pojo.BulkEmailUserAttachModel;
import gov.nic.uwp.webservice.pojo.DraftMails;
import gov.nic.uwp.webservice.pojo.DraftSms;
import gov.nic.uwp.webservice.pojo.EmailModel;
import gov.nic.uwp.webservice.pojo.SmsModel;
import gov.nic.uwp.webservice.pojo.model.Message;
import gov.nic.uwp.webservice.pojo.model.ResponseMessage;
import gov.nic.uwp.webservice.services.ResourceServiceRequestValidator;
import gov.nic.uwp.webservice.services.SmsEmailRequestProcessorService;
import gov.nic.uwp.webservice.util.Util;

// TODO: need to be verified from client [TESTING]
/**
 * The Class APIWebServiceResourceHandler.
 */

/* @RequestScoped - resource instance per request and for subsequent request */
/* @PerLookup - the resource instance is created every time */
/* @Singleton - only one instance per jax-rs application */
@Path("/webservices")
@RequestScoped
@net.bull.javamelody.MonitoredWithSpring
public class APIWebServiceResourceHandler implements ApplicationConstants {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;
	private static final Integer Zero = new Integer(0);
	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(APIWebServiceResourceHandler.class);
	/** The validator instance. */
	@Autowired
	private ResourceServiceRequestValidator validatorInstance;

	/** The sms email request processor service. */
	@Autowired
	private SmsEmailRequestProcessorService smsEmailRequestProcessorService;

	/**
	 * Gets the sms email request processor service.
	 *
	 * @return the sms email request processor service
	 */
	public SmsEmailRequestProcessorService getSmsEmailRequestProcessorService() {
		return smsEmailRequestProcessorService;
	}

	public void setSmsEmailRequestProcessorService(SmsEmailRequestProcessorService smsEmailRequestProcessorService) {
		this.smsEmailRequestProcessorService = smsEmailRequestProcessorService;
	}

	/**
	 * Gets the serialversionuid.
	 *
	 * @return the serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * Gets the logger.
	 *
	 * @return the logger
	 */
	public static Logger getLogger() {
		return logger;
	}

	/**
	 * Gets the validator instance.
	 *
	 * @return the validator instance
	 */
	public ResourceServiceRequestValidator getValidatorInstance() {
		return validatorInstance;
	}

	/**
	 * Sets the validator instance.
	 *
	 * @param validatorInstance
	 *            the new validator instance
	 */
	public void setValidatorInstance(ResourceServiceRequestValidator validatorInstance) {
		this.validatorInstance = validatorInstance;
	}

	/**
	 * Sms request processor.
	 *
	 * @param smsModel
	 *            the sms model
	 * @param uriInfo
	 *            the uri info
	 * @return the response
	 * @throws GenericConstraintViolationException
	 *             the generic constraint violation exception
	 */
	@POST
	@Path("/sms")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response smsRequestProcessor(SmsModel smsModel, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */
		validatorInstance.smsRequestProcessorInputParametersValidator(smsModel);// End validation

		DraftSms draftSms = new DraftSms();
		ResponseMessage responseMessage;
		Message message;

		if (logger.isDebugEnabled()) {
			logger.info("...SmsRequestProcessor being executed...");
		}
		/* begin Object preparation to save in database */
		draftSms.setMessageBody(smsModel.getMessageBody());
		draftSms.setToType(smsModel.getMobileNumber());
		draftSms.setDltTemplateId(smsModel.getDltTemplateId());
		draftSms.setStatus(Zero);// Zero means it goes to Queue once processed it would be automatically becomes
									// 1(One)
		/* END Object preparation to save in database */

		Integer status = smsEmailRequestProcessorService
				.saveSmsRequestToProcessQueue(draftSms);/* Saving Object into Database */

		if (status != null) {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("SMS has been sent.");
			message.setReferenceNumber(String.valueOf(status));
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}

	/**
	 * Sms request processor.
	 *
	 * @param smsModel
	 *            the sms model
	 * @param uriInfo
	 *            the uri info
	 * @return the response
	 * @throws GenericConstraintViolationException
	 *             the generic constraint violation exception
	 */
	@POST
	@Path("/sms/instantsms")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response SendSmsDirectlyProcessor(SmsModel smsModel, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */
		validatorInstance.smsRequestProcessorInputParametersValidator(smsModel);// End validation
		ResponseMessage responseMessage;
		Message message;

		String result = smsEmailRequestProcessorService.sendSmsInstantly(smsModel);
		if (logger.isDebugEnabled() && result != null && result.length() > 0) {
			logger.info("____________________________________________");
			logger.info("instantsms being executed...");
			logger.info(result);
			logger.info("____________________________________________");
		}

		responseMessage = new ResponseMessage();
		message = new Message();
		message.setStatusCode("1001");
		message.setStatusMessage("SMS has been sent instantly.");
		message.setReferenceNumber("Not Required");
		responseMessage.setMessage(message);
		return Response.ok(200).entity(responseMessage).build();

	}

	/**
	 * Sms request processor.
	 *
	 * @param smsModel
	 *            the sms model
	 * @param uriInfo
	 *            the uri info
	 * @return the response
	 * @throws GenericConstraintViolationException
	 *             the generic constraint violation exception
	 * @pathparm hindi processor
	 */
	@POST
	@Path("/sms/instantsms/hindi")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response SendSmsDirectlyProcessorHindi(SmsModel smsModel, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */
		validatorInstance.smsRequestProcessorInputParametersValidator(smsModel);// End validation
		ResponseMessage responseMessage;
		Message message;

		String result = smsEmailRequestProcessorService.sendSmsInstantly(smsModel, 2); // zero for hindi
		if (logger.isDebugEnabled() && result != null && result.length() > 0) {
			logger.info("Hindi instantsms being executed...");
			logger.info("if result is null  means failed to send>> " + result);
		}

		responseMessage = new ResponseMessage();
		if (result != null) {
			if(result.equals("NO_DLT_Template_Id"))
{
	message = new Message();
	message.setStatusCode("9001");
	message.setStatusMessage("No Template ID, Error while processing, Please try again.");
	message.setReferenceNumber("Not Required");
	responseMessage.setMessage(message);
	return Response.ok(400).entity(responseMessage).build();
}
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("SMS has been sent instantly.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}

	@POST
	@Path("/email")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response emailRequestProcessor(EmailModel emailModel, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */
		validatorInstance.emailRequestProcessorInputParametersValidator(emailModel);// End validation

		DraftMails draftMails = new DraftMails();
		ResponseMessage responseMessage;
		Message message;

		if (logger.isDebugEnabled()) {
			logger.info("...emailRequestProcessor being executed...");
		}
		/* begin Object preparation to save in database */
		draftMails.setMessageBody(emailModel.getEmailBody());
		draftMails.setToType(emailModel.getEmailId());
		draftMails.setSubject(emailModel.getSubject());
		draftMails.setRefId(Zero);
		draftMails.setStatus(Zero);// Zero means it goes to Queue once processed it would be automatically becomes
									// 1(One)
		/* END Object preparation to save in database */

		Integer status = smsEmailRequestProcessorService
				.saveEmailRequestToProcessQueue(draftMails);/* Saving Object into Database */

		if (status != null) {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("Email has been sent.");
			message.setReferenceNumber(String.valueOf(status));
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}

	
	@POST
	@Path("/otpemail")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response genericOtpEmailRequestProcessor(EmailModel emailModel, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */
		validatorInstance.emailRequestProcessorInputParametersValidator(emailModel);// End validation

		ResponseMessage responseMessage;
		Message message;

		if (logger.isDebugEnabled()) {
			logger.info("OTP EmailRequestProcessor being executed...");
		}

		boolean status = smsEmailRequestProcessorService
				.sendOtpEmailRequestToeMailServer(emailModel);/* Sending emails */

		if (status) {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("Email has been sent.");
			message.setReferenceNumber(String.valueOf(status));
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}
	
	
	@POST
	@Path("/bulkemail")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response genericBulkEmailRequestProcessor(BulkEmailModel bulkEmailModel, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */
		validatorInstance.emailRequestProcessorInputParametersValidator(bulkEmailModel);// End validation

		ResponseMessage responseMessage;
		Message message;

		if (logger.isDebugEnabled()) {
			logger.info("bulk EmailRequestProcessor being executed...");
		}

		boolean status = smsEmailRequestProcessorService
				.sendbulkEmailRequestToeMailServer(bulkEmailModel);/* Sending emails */

		if (status) {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("Email has been sent.");
			message.setReferenceNumber(String.valueOf(status));
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}
	
	
	@POST
	@Path("/bulkemailuser")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response genericBulkEmailUserRequestProcessor(BulkEmailModelUser bulkEmailModelUser, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */
		validatorInstance.emailRequestProcessorInputParametersValidator(bulkEmailModelUser);// End validation

		ResponseMessage responseMessage;
		Message message;

		if (logger.isDebugEnabled()) {
			logger.info("bulk EmailRequestProcessor being executed...");
		}

		boolean status = smsEmailRequestProcessorService
				.sendbulkEmailRequestToeMailServer(bulkEmailModelUser);/* Sending emails */

		if (status) {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("Email has been sent.");
			message.setReferenceNumber(String.valueOf(status));
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}
	
	//////////// attachment start
	@POST
	@Path("/bulkemailuserattachment")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response genericBulkEmailAttachmentRequestProcessor(BulkEmailUserAttachModel bulkEmailUserAttachModel, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */
		validatorInstance.emailRequestProcessorInputParametersValidator(bulkEmailUserAttachModel);// End validation

		ResponseMessage responseMessage;
		Message message;

		if (logger.isDebugEnabled()) {
			logger.info("bulk EmailRequestProcessor being executed...");
		}

		boolean status = smsEmailRequestProcessorService
				.sendbulkEmailRequestToeMailServer(bulkEmailUserAttachModel);/* Sending emails */

		if (logger.isDebugEnabled()) {
			logger.info("function completed...");
		}
		
		if (status) {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("Email has been sent.");
			message.setReferenceNumber(String.valueOf(status));
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}
	
	
	///////////////// attachment end
	
	private static InputStream cloneInputStream(final InputStream inputStream) {
		try {
			inputStream.mark(0);
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			byte[] buffer = new byte[1024];
			int readLength = 0;
			while ((readLength = inputStream.read(buffer)) != -1) {
				outputStream.write(buffer, 0, readLength);
			}
			outputStream.flush();
			return new ByteArrayInputStream(outputStream.toByteArray());
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return null;
	}

	@POST
	@Path("/bulkemail/withattachment")
	@Consumes(MediaType.MULTIPART_FORM_DATA)
	@Produces(MediaType.APPLICATION_JSON)
	public Response sendEmailAttachmentRequestProcessor(@FormDataParam("file") InputStream inputStreamAsaFile,
			@FormDataParam("file") FormDataContentDisposition fileDisposition,
			@FormDataParam("emailParameters") FormDataBodyPart bulkEmailModel, @Context UriInfo uriInfo)
			throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */

		InputStream clonedInputStream = APIWebServiceResourceHandler.cloneInputStream(inputStreamAsaFile);

		bulkEmailModel.setMediaType(MediaType.APPLICATION_JSON_TYPE);
		BulkEmailModel bulkEmailModelObject = bulkEmailModel.getValueAs(BulkEmailModel.class);
		validatorInstance.emailRequestProcessorInputParametersValidator(bulkEmailModelObject);// End validation
		ResponseMessage responseMessage;
		Message message;
		String fileName = fileDisposition.getFileName();
		String mediaType = Util.detectFileType(inputStreamAsaFile, fileName);

		if (logger.isDebugEnabled()) {
			logger.info("bulk attached EmailRequestProcessor being executed...");
		}
		byte[] FilebyteArray = null;
		try {
			FilebyteArray = IOUtils.toByteArray(clonedInputStream);
		} catch (IOException exceptionObject) {
			if (logger.isDebugEnabled()) {
				logger.debug(exceptionObject.getMessage());
			}
			exceptionObject.printStackTrace();
		}

		boolean status = smsEmailRequestProcessorService.sendbulkEmailRequestToeMailServer(bulkEmailModelObject,
				FilebyteArray, mediaType, fileName);/* Sendinf emails */

		if (status) {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("Email has been sent with attachment");
			message.setReferenceNumber(String.valueOf(status));
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}

	@POST
	@Path("/bulkemail/withattachment/native")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response sendEmailAttachmentRequestProcessor(BulkEmailAttachment bulkEmailAttachment,
			@Context UriInfo uriInfo) throws GenericConstraintViolationException {
		/**
		 * Validating input parameters and throw exception directly to client throw new
		 * GenericConstraintViolationException
		 */

		System.out.println(bulkEmailAttachment);
		BulkEmailModel bulkEmailModelObject = new BulkEmailModel();
		bulkEmailModelObject.setTo(bulkEmailAttachment.getTo());
		bulkEmailModelObject.setCc(bulkEmailAttachment.getCc());
		bulkEmailModelObject.setCc(bulkEmailAttachment.getBcc());
		bulkEmailModelObject.setContentType(bulkEmailAttachment.getContentType());
		bulkEmailModelObject.setEmailBody(bulkEmailAttachment.getEmailBody());
		bulkEmailModelObject.setSubject(bulkEmailAttachment.getSubject());

		// validatorInstance.emailRequestProcessorInputParametersValidator(bulkEmailModelObject);//End
		// validation
		ResponseMessage responseMessage;
		Message message;

		boolean status = smsEmailRequestProcessorService.sendbulkEmailRequestToeMailServer(bulkEmailModelObject,
				bulkEmailAttachment.getAttachment(), bulkEmailAttachment.getAttachmentMimeType(),
				bulkEmailAttachment.getAttachmentFileName());/* Sendinf emails */

		if (status) {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("1001");
			message.setStatusMessage("Email has been sent with attachment");
			message.setReferenceNumber(String.valueOf(status));
			responseMessage.setMessage(message);
			return Response.ok(200).entity(responseMessage).build();
		} else {
			responseMessage = new ResponseMessage();
			message = new Message();
			message.setStatusCode("9001");
			message.setStatusMessage("Error while processing, Please try again.");
			message.setReferenceNumber("Not Required");
			responseMessage.setMessage(message);
			return Response.ok(400).entity(responseMessage).build();
		}

	}

}
