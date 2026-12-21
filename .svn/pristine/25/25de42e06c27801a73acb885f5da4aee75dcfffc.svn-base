/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Oct 20, 2015
 * @FileName GenericConstraintViolationExceptionMapper.java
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
 * The Class GenericConstraintViolationExceptionMapper.
 */
@Provider
@net.bull.javamelody.MonitoredWithSpring
public class GenericConstraintViolationExceptionMapper implements ExceptionMapper<GenericConstraintViolationException> {

	/* (non-Javadoc)
	 * @see javax.ws.rs.ext.ExceptionMapper#toResponse(java.lang.Throwable)
	 */
	@Override
	public Response toResponse(GenericConstraintViolationException violationException) {
		// TODO Generic Constraint Violation Exception Mapper implementation
		ErrorMessage errorMessage=new ErrorMessage(violationException.getMessage(),WebserviceMessageConstant.ERROR_CONDITION,"it EITHER violates not-null constraint OR DUPLICATE_KEY_VALUE_VIOLATES_UNIQUE_CONSTRAINT");
		return Response.status(Status.NOT_ACCEPTABLE)
				.entity(errorMessage)
				.type("application/json")
				.build();
	}

}
