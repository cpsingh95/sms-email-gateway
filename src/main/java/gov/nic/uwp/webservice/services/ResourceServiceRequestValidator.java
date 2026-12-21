/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Aug 6, 2015
 * @FileName ResourceServiceRequestValidator.java
 * @ProjectFullName Shram Suvidha Data Sharing System
 * @ProjectName SSDS
 * @LeagalInfo  Copyright 2015 Shram Suvidha - Unified Portal for Labour and Employment  All Rights Reserved.
 * @Redistribution Redistribution and use in source and binary forms, with or without modification, are NOT permitted.
 */
package gov.nic.uwp.webservice.services;

import gov.nic.uwp.webservice.pojo.BulkEmailModel;
import gov.nic.uwp.webservice.pojo.BulkEmailModelUser;
import gov.nic.uwp.webservice.pojo.BulkEmailUserAttachModel;
import gov.nic.uwp.webservice.pojo.EmailModel;
import gov.nic.uwp.webservice.pojo.SmsModel;

// TODO: Auto-generated Javadoc
/**
 * The Interface ResourceServiceRequestValidator.
 */
@net.bull.javamelody.MonitoredWithSpring
public interface  ResourceServiceRequestValidator {

	public void smsRequestProcessorInputParametersValidator(SmsModel smsModel);
	public void emailRequestProcessorInputParametersValidator(EmailModel emailModel);
	void emailRequestProcessorInputParametersValidator(BulkEmailModel emailModel);
	
	void emailRequestProcessorInputParametersValidator(BulkEmailModelUser emailModel);
	public void emailRequestProcessorInputParametersValidator(BulkEmailUserAttachModel emailModel);
	
}
