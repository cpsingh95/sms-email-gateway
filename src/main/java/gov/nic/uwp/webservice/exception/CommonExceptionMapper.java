/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Aug 5, 2015
 * @FileName CommonExceptionMapper.java
 * @ProjectFullName Shram Suvidha Data Sharing System
 * @ProjectName SSDS
 * @LeagalInfo  Copyright 2015 Shram Suvidha - Unified Portal for Labour and Employment  All Rights Reserved.
 * @Redistribution Redistribution and use in source and binary forms, with or without modification, are NOT permitted.
*/  

 
package gov.nic.uwp.webservice.exception;
import gov.nic.uwp.webservice.interfaces.WebserviceMessageConstant;
import gov.nic.uwp.webservice.pojo.model.ErrorMessage;
import gov.nic.uwp.webservice.service.message.RetrieveMessageFromDBRefWebserviceMessageClass;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;


// TODO: Auto-generated Javadoc
/*The Class CommonExceptionMapper.*/

@Provider
@net.bull.javamelody.MonitoredWithSpring
public class CommonExceptionMapper extends RetrieveMessageFromDBRefWebserviceMessageClass implements ExceptionMapper<Throwable>{

	 
	@Override
	public Response toResponse(Throwable common) {
		ErrorMessage errorMessage=new ErrorMessage(retrieveMessageFromRefWebserviceMessage(WebserviceMessageConstant.ERROR_CONDITION),WebserviceMessageConstant.ERROR_CONDITION,"INTERNAL_SERVER_ERROR");
		return Response.status(Status.INTERNAL_SERVER_ERROR)
				.entity(errorMessage)
				.type("application/json")
				.build();
	}		

}
		