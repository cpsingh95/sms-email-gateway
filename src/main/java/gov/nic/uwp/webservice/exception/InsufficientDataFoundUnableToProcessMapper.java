/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Aug 6, 2015
 * @FileName InsufficientDataFoundUnableToProcessMapper.java
 * @ProjectFullName Shram Suvidha Data Sharing System
 * @ProjectName SSDS
 * @LeagalInfo  Copyright 2015 Shram Suvidha - Unified Portal for Labour and Employment  All Rights Reserved.
 * @Redistribution Redistribution and use in source and binary forms, with or without modification, are NOT permitted.
 */
package gov.nic.uwp.webservice.exception;

import gov.nic.uwp.webservice.interfaces.WebserviceMessageConstant;
import gov.nic.uwp.webservice.pojo.model.ErrorMessage;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

// TODO: Auto-generated Javadoc
/**
 * The Class InsufficientDataFoundUnableToProcessMapper.
 */
@Provider
@net.bull.javamelody.MonitoredWithSpring
public class InsufficientDataFoundUnableToProcessMapper implements ExceptionMapper<InsufficientDataFoundUnableToProcess>{

	/* (non-Javadoc)
	 * @see javax.ws.rs.ext.ExceptionMapper#toResponse(java.lang.Throwable)
	 */
	@Override
	public Response toResponse(InsufficientDataFoundUnableToProcess unableToProcess) {
		ErrorMessage errorMessage=new ErrorMessage(unableToProcess.getMessage(),WebserviceMessageConstant.ERROR_CONDITION,"Insufficient Data Found, Unable To Process Your Request!");
		return Response.status(Status.NOT_ACCEPTABLE)
				.entity(errorMessage)
				.type("application/json")
				.build();
	}
	

}
