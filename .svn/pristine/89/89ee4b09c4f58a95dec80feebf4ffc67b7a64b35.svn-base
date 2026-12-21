/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Aug 6, 2015
 * @FileName InvalidInputParametersMapper.java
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

@Provider
@net.bull.javamelody.MonitoredWithSpring
public class InvalidInputParametersMapper  implements WebserviceMessageConstant, ExceptionMapper<InvalidInputParameters>{

	
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see javax.ws.rs.ext.ExceptionMapper#toResponse(java.lang.Throwable)*/
	 
	@Override
	public Response toResponse(InvalidInputParameters invalid) {
		ErrorMessage errorMessage=new ErrorMessage(invalid.getMessage(),WebserviceMessageConstant.RECORD_NOT_FOUND,"Invalid InputParameters,its Not Acceptable");
		return Response.status(Status.NOT_ACCEPTABLE)
				.entity(errorMessage)
				.type("application/json")
				.build();
	}

}
