/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Oct 20, 2015
 * @FileName AccessDeniedForbiddenExceptionMapper.java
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
 * The Class AccessDeniedForbiddenException.
 */
@Provider
@net.bull.javamelody.MonitoredWithSpring
public class AccessDeniedForbiddenExceptionMapper implements ExceptionMapper<AccessDeniedForbiddenException>{

	/* (non-Javadoc)
	 * @see javax.ws.rs.ext.ExceptionMapper#toResponse(java.lang.Throwable)
	 */
	@Override
	public Response toResponse(AccessDeniedForbiddenException Forbidden) {
		ErrorMessage errorMessage=new ErrorMessage(Forbidden.getMessage(),WebserviceMessageConstant.UNAUTHORISED_ACCESS,"You don't have permission to access on this Web Service Server...");
		return Response.status(Status.FORBIDDEN)
				.entity(errorMessage)
				.type("application/json")
				.build();
	}

		

}
