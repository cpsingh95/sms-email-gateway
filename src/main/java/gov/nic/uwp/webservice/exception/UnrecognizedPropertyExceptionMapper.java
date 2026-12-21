/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Feb 5, 2016
 * @FileName UnrecognizedPropertyExceptionMapper.java
 * @ProjectFullName Shram Suvidha Data Sharing System
 * @ProjectName SSDS
 * @LeagalInfo  Copyright 2015 Shram Suvidha - Unified Portal for Labour and Employment  All Rights Reserved.
 * @Redistribution Redistribution and use in source and binary forms, with or without modification, are NOT permitted.
 */
package gov.nic.uwp.webservice.exception;

import gov.nic.uwp.webservice.interfaces.WebserviceMessageConstant;
import gov.nic.uwp.webservice.pojo.model.ErrorMessage;
import gov.nic.uwp.webservice.service.message.RetrieveMessageFromDBRefWebserviceMessageClass;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;

@Provider
@net.bull.javamelody.MonitoredWithSpring
public class UnrecognizedPropertyExceptionMapper extends RetrieveMessageFromDBRefWebserviceMessageClass implements 
WebserviceMessageConstant, ExceptionMapper<UnrecognizedPropertyException>
{

    /** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("deprecation")
	@Override
    public Response toResponse(UnrecognizedPropertyException exception)
    {
    	ErrorMessage errorMessage = new ErrorMessage("'" + exception.getUnrecognizedPropertyName() + "' is an unrecognized field.",
				WebserviceMessageConstant.PARAMETER_INVALID_IDENTIFIER,"BAD_REQUEST");
    	
        return Response
                .status(Response.Status.BAD_REQUEST)
                .entity(errorMessage)
                .type( MediaType.APPLICATION_JSON)
                .build();
    }

}