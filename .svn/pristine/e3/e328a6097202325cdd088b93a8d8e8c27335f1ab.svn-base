/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Aug 6, 2015
 * @FileName DataNotFoundExceptionMapper.java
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
 * The Class DataNotFoundExceptionMapper.
 */
@Provider
@net.bull.javamelody.MonitoredWithSpring
public class DataNotFoundExceptionMapper implements ExceptionMapper<DataNotFoundException>{

	/* (non-Javadoc)
	 * @see javax.ws.rs.ext.ExceptionMapper#toResponse(java.lang.Throwable)
	 */
	@Override
	public Response toResponse(DataNotFoundException notFound) {
		ErrorMessage errorMessage=new ErrorMessage(notFound.getMessage(),WebserviceMessageConstant.RECORD_NOT_FOUND,"NOT_FOUND");
		return Response.status(Status.NOT_FOUND)
				.entity(errorMessage)
				.type("application/json")
				.build();
	}

		

}
