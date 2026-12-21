/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Oct 20, 2015
 * @FileName UserAuthenticationExceptionMapper.java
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
 * The Class UserAuthenticationExceptionMapper.
 */
@Provider
@net.bull.javamelody.MonitoredWithSpring
public class UserAuthenticationExceptionMapper  implements WebserviceMessageConstant, ExceptionMapper<UserAuthenticationException>{

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see javax.ws.rs.ext.ExceptionMapper#toResponse(java.lang.Throwable)
	 */
	@Override
	public Response toResponse(UserAuthenticationException invalid) {
		ErrorMessage errorMessage=new ErrorMessage(invalid.getMessage(),WebserviceMessageConstant.UNAUTHORISED_ACCESS,"Authentication failed, Authentication was not successful");
		return Response.status(Status.NOT_ACCEPTABLE)
				.entity(errorMessage)
				.type("application/json")
				.build();
	}

}
