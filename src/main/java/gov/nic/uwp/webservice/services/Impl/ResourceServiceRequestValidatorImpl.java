/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Jul 29, 2015
 * @FileName ResourceServiceRequestValidatorImpl.java
 * @ProjectFullName Shram Suvidha Data Sharing System
 * @ProjectName SSDS
 * @LeagalInfo  Copyright 2015 Shram Suvidha - Unified Portal for Labour and Employment  All Rights Reserved.
 * @Redistribution Redistribution and use in source and binary forms, with or without modification, are NOT permitted.
 */
package gov.nic.uwp.webservice.services.Impl;

import javax.xml.bind.DatatypeConverter; // Java 7-safe Base64 - java.util.Base64 requires Java 8

import org.apache.log4j.Logger;

import gov.nic.uwp.webservice.exception.GenericConstraintViolationException;
import gov.nic.uwp.webservice.interfaces.ApplicationConstants;
import gov.nic.uwp.webservice.pojo.AttachmentModel;
import gov.nic.uwp.webservice.pojo.BulkEmailModel;
import gov.nic.uwp.webservice.pojo.BulkEmailModelUser;
import gov.nic.uwp.webservice.pojo.BulkEmailUserAttachModel;
import gov.nic.uwp.webservice.pojo.EmailModel;
import gov.nic.uwp.webservice.pojo.SmsModel;
import gov.nic.uwp.webservice.service.message.RetrieveMessageFromDBRefWebserviceMessageClass;
import gov.nic.uwp.webservice.services.ResourceServiceRequestValidator;
import gov.nic.uwp.webservice.util.Util;

@net.bull.javamelody.MonitoredWithSpring
public class ResourceServiceRequestValidatorImpl
        extends RetrieveMessageFromDBRefWebserviceMessageClass
        implements ResourceServiceRequestValidator, ApplicationConstants {

    private static final long serialVersionUID = 1L;

    // Own logger - the inherited 'logger' field resolves to EmailGateWayService.class
    // and mislabels every log line from this class.
    private static final Logger validatorLogger = Logger.getLogger(ResourceServiceRequestValidatorImpl.class);

    private static final long MAX_ATTACHMENT_BYTES = 5L * 1024 * 1024; // keep in sync with EmailGateWayService
    private static final int MAX_ATTACHMENTS = 10;

    @Override
    public void smsRequestProcessorInputParametersValidator(SmsModel smsModel) {
        if (smsModel == null)
            throw new GenericConstraintViolationException("Invalid Input Parameters, Please Provide Parameters");
        else if (smsModel.getAccessKey() == null || smsModel.getAccessKey().length() == 0)
            throw new GenericConstraintViolationException("Invalid Request Parameters, Please Provide accessKey field");
        else if (smsModel.getDataSourceAgencyName() == null || smsModel.getDataSourceAgencyName().length() == 0)
            throw new GenericConstraintViolationException("Invalid Data Source Agency Name, Please Provide dataSourceAgencyName field");
        else if (smsModel.getMobileNumber() == null || smsModel.getMobileNumber().length() == 0 || smsModel.getMobileNumber().length() < 10)
            throw new GenericConstraintViolationException("mobileNumber is either null or empty, Please Provide mobileNumber field");
        else if (!(validateMobileNumberSequence(smsModel.getMobileNumber())))
            throw new GenericConstraintViolationException("mobileNumber must start with 9, 8 or 7, Please Provide mobileNumber field");
        else if (smsModel.getMessageBody() == null || smsModel.getMessageBody().length() == 0)
            throw new GenericConstraintViolationException("messageBody is either null or empty, Please Provide MessageBody field");
        else if (smsModel.getDltTemplateId() == null || smsModel.getDltTemplateId().length() == 0)
            throw new GenericConstraintViolationException("DLT Template Id is either null or empty, Please Provide DLT Template Id field");
    }

    private boolean validateMobileNumberSequence(String mobileNumber) {
        return mobileNumber.startsWith("9") || mobileNumber.startsWith("8")
                || mobileNumber.startsWith("7") || mobileNumber.startsWith("6");
    }

    @Override
    public void emailRequestProcessorInputParametersValidator(EmailModel emailModel) {
        if (emailModel == null)
            throw new GenericConstraintViolationException("Invalid Input Parameters, Please Provide Parameters");
        else if (emailModel.getAccessKey() == null || emailModel.getAccessKey().length() == 0)
            throw new GenericConstraintViolationException("Invalid Request Parameters, Please Provide accessKey field");
        else if (emailModel.getDataSourceAgencyName() == null || emailModel.getDataSourceAgencyName().length() == 0)
            throw new GenericConstraintViolationException("Invalid Data Source Agency Name, Please Provide dataSourceAgencyName field");
        else if (emailModel.getEmailId() == null || emailModel.getEmailId().length() == 0 || !(Util.isEmailAddressValid(emailModel.getEmailId())))
            throw new GenericConstraintViolationException("EmailId is either null or empty, Please Provide EmailId field");
        else if (emailModel.getSubject() == null || emailModel.getSubject().length() == 0)
            throw new GenericConstraintViolationException("Subject is either null or empty, Please Provide Subject field");
        else if (emailModel.getEmailBody() == null || emailModel.getEmailBody().length() == 0)
            throw new GenericConstraintViolationException("EmailBody is either null or empty, Please Provide EmailBody field");
    }

    @Override
    public void emailRequestProcessorInputParametersValidator(BulkEmailModel emailModel) {
        try {
            if (emailModel == null)
                throw new GenericConstraintViolationException("Invalid Input Parameters, Please Provide Parameters");
            if (emailModel.getAccessKey() == null || emailModel.getAccessKey().length() == 0)
                throw new GenericConstraintViolationException("Invalid Request Parameters, Please Provide accessKey field");
            if (emailModel.getDataSourceAgencyName() == null || emailModel.getDataSourceAgencyName().length() == 0)
                throw new GenericConstraintViolationException("Invalid Data Source Agency Name, Please Provide dataSourceAgencyName field");
            if (emailModel.getSubject() == null || emailModel.getSubject().length() == 0)
                throw new GenericConstraintViolationException("Subject is either null or empty, Please Provide Subject field");
            if (emailModel.getEmailBody() == null || emailModel.getEmailBody().length() == 0)
                throw new GenericConstraintViolationException("EmailBody is either null or empty, Please Provide EmailBody field");

            boolean bcc = emailModel.getBcc() != null && emailModel.getBcc().length() > 0;
            boolean cc = emailModel.getCc() != null && emailModel.getCc().length() > 0;
            boolean to = emailModel.getTo() != null && emailModel.getTo().length() > 0;

            if (!(to || cc || bcc))
                throw new GenericConstraintViolationException("Please provide atleast one recipient type like To,CC,BCC");

            if (emailModel.getContentType() == null || emailModel.getContentType().length() == 0)
                throw new GenericConstraintViolationException("content type can`t be null or empty");

            boolean plainContentTypestatus = "text/plain".equals(emailModel.getContentType().trim());
            boolean htmlContentTypestatus = "text/html".equals(emailModel.getContentType().trim());

            if (!(plainContentTypestatus || htmlContentTypestatus))
                throw new GenericConstraintViolationException("content type must be [text/plain] or [text/html]");

        } catch (GenericConstraintViolationException gcve) {
            throw gcve;
        } catch (Throwable unexpected) {
            validatorLogger.error("Unexpected error while validating BulkEmailModel request: "
                    + unexpected.getClass().getName() + " - " + unexpected.getMessage(), unexpected);
            throw new GenericConstraintViolationException("Invalid Input Parameters, Please check the request payload");
        }
    }

    @Override
    public void emailRequestProcessorInputParametersValidator(BulkEmailModelUser emailModel) {
        try {
            if (emailModel == null)
                throw new GenericConstraintViolationException("Invalid Input Parameters, Please Provide Parameters");
            if (emailModel.getAccessKey() == null || emailModel.getAccessKey().length() == 0)
                throw new GenericConstraintViolationException("Invalid Request Parameters, Please Provide accessKey field");
            if (emailModel.getDataSourceAgencyName() == null || emailModel.getDataSourceAgencyName().length() == 0)
                throw new GenericConstraintViolationException("Invalid Data Source Agency Name, Please Provide dataSourceAgencyName field");
            if (emailModel.getSubject() == null || emailModel.getSubject().length() == 0)
                throw new GenericConstraintViolationException("Subject is either null or empty, Please Provide Subject field");
            if (emailModel.getEmailBody() == null || emailModel.getEmailBody().length() == 0)
                throw new GenericConstraintViolationException("EmailBody is either null or empty, Please Provide EmailBody field");

            boolean bcc = emailModel.getBcc() != null && emailModel.getBcc().length() > 0;
            boolean cc = emailModel.getCc() != null && emailModel.getCc().length() > 0;
            boolean to = emailModel.getTo() != null && emailModel.getTo().length() > 0;
            boolean from = emailModel.getFrom() != null && emailModel.getFrom().length() > 0;

            if (!(to || cc || bcc))
                throw new GenericConstraintViolationException("Please provide atleast one recipient type like To,CC,BCC");

            if (emailModel.getContentType() == null || emailModel.getContentType().length() == 0)
                throw new GenericConstraintViolationException("content type can`t be null or empty");

            boolean plainContentTypestatus = "text/plain".equals(emailModel.getContentType().trim());
            boolean htmlContentTypestatus = "text/html".equals(emailModel.getContentType().trim());

            if (!(plainContentTypestatus || htmlContentTypestatus))
                throw new GenericConstraintViolationException("content type must be [text/plain] or [text/html]");
            if (!from)
                throw new GenericConstraintViolationException("Please provide sender email id");

        } catch (GenericConstraintViolationException gcve) {
            throw gcve;
        } catch (Throwable unexpected) {
            validatorLogger.error("Unexpected error while validating BulkEmailModelUser request: "
                    + unexpected.getClass().getName() + " - " + unexpected.getMessage(), unexpected);
            throw new GenericConstraintViolationException("Invalid Input Parameters, Please check the request payload");
        }
    }

    @Override
    public void emailRequestProcessorInputParametersValidator(BulkEmailUserAttachModel emailModel) {
        try {
            validatorLogger.info("BulkEmailUserAttachModel validation start");

            if (emailModel == null)
                throw new GenericConstraintViolationException("Invalid Input Parameters, Please Provide Parameters");

            if (emailModel.getAccessKey() == null || emailModel.getAccessKey().length() == 0)
                throw new GenericConstraintViolationException("Invalid Request Parameters, Please Provide accessKey field");
            if (emailModel.getDataSourceAgencyName() == null || emailModel.getDataSourceAgencyName().length() == 0)
                throw new GenericConstraintViolationException("Invalid Data Source Agency Name, Please Provide dataSourceAgencyName field");
            if (emailModel.getSubject() == null || emailModel.getSubject().length() == 0)
                throw new GenericConstraintViolationException("Subject is either null or empty, Please Provide Subject field");
            if (emailModel.getEmailBody() == null || emailModel.getEmailBody().length() == 0)
                throw new GenericConstraintViolationException("EmailBody is either null or empty, Please Provide EmailBody field");

            boolean bcc = emailModel.getBcc() != null && emailModel.getBcc().length() > 0;
            boolean cc = emailModel.getCc() != null && emailModel.getCc().length() > 0;
            boolean to = emailModel.getTo() != null && emailModel.getTo().length() > 0;
            boolean from = emailModel.getFrom() != null && emailModel.getFrom().length() > 0;

            if (!(to || cc || bcc))
                throw new GenericConstraintViolationException("Please provide atleast one recipient type like To,CC,BCC");

            if (emailModel.getContentType() == null || emailModel.getContentType().length() == 0)
                throw new GenericConstraintViolationException("content type can`t be null or empty");

            boolean plainContentTypestatus = "text/plain".equals(emailModel.getContentType().trim());
            boolean htmlContentTypestatus = "text/html".equals(emailModel.getContentType().trim());

            if (!(plainContentTypestatus || htmlContentTypestatus))
                throw new GenericConstraintViolationException("content type must be [text/plain] or [text/html]");
            if (!from)
                throw new GenericConstraintViolationException("Please provide sender email id");

            if (emailModel.getAttachments() != null) {

                if (emailModel.getAttachments().size() > MAX_ATTACHMENTS)
                    throw new GenericConstraintViolationException(
                            "Too many attachments. Maximum allowed is " + MAX_ATTACHMENTS + ".");

                for (AttachmentModel attachment : emailModel.getAttachments()) {

                    if (attachment == null)
                        throw new GenericConstraintViolationException("Attachment entry cannot be null.");

                    if (attachment.getFileName() == null
                            || !attachment.getFileName().toLowerCase().endsWith(".pdf"))
                        throw new GenericConstraintViolationException("Only PDF attachments are allowed.");

                    if (attachment.getFileContent() == null || attachment.getFileContent().trim().isEmpty())
                        throw new GenericConstraintViolationException("PDF content cannot be empty.");

                    byte[] decoded;
                    try {
                        // Java 7-safe Base64 decode
                        decoded = DatatypeConverter.parseBase64Binary(attachment.getFileContent());
                    } catch (IllegalArgumentException badBase64) {
                        throw new GenericConstraintViolationException(
                                "Attachment '" + attachment.getFileName() + "' is not valid Base64 content.");
                    }

                    if (decoded.length == 0)
                        throw new GenericConstraintViolationException(
                                "Attachment '" + attachment.getFileName() + "' decoded to empty content.");

                    if (decoded.length > MAX_ATTACHMENT_BYTES)
                        throw new GenericConstraintViolationException(
                                "Attachment '" + attachment.getFileName() + "' exceeds the maximum allowed size of "
                                        + (MAX_ATTACHMENT_BYTES / (1024 * 1024)) + " MB.");
                }
            }

            validatorLogger.info("BulkEmailUserAttachModel validation passed");

        } catch (GenericConstraintViolationException gcve) {
            validatorLogger.warn("Validation failed for BulkEmailUserAttachModel: " + gcve.getMessage());
            throw gcve;
        } catch (Throwable unexpected) {
            validatorLogger.error("Unexpected Throwable while validating BulkEmailUserAttachModel request: "
                    + unexpected.getClass().getName() + " - " + unexpected.getMessage(), unexpected);
            throw new GenericConstraintViolationException("Invalid Input Parameters, Please check the request payload");
        }
    }
}