/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Aug 6, 2015
 * @FileName InsufficientDataFoundUnableToProcess.java
 * @ProjectFullName Shram Suvidha Data Sharing System
 * @ProjectName SSDS
 * @LeagalInfo  Copyright 2015 Shram Suvidha - Unified Portal for Labour and Employment  All Rights Reserved.
 * @Redistribution Redistribution and use in source and binary forms, with or without modification, are NOT permitted.
 */
package gov.nic.uwp.webservice.exception;

// TODO: Auto-generated Javadoc
/**
 * The Class InsufficientDataFoundUnableToProcess.
 */
@net.bull.javamelody.MonitoredWithSpring
public class InsufficientDataFoundUnableToProcess extends RuntimeException{

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new insufficient data found unable to process.
	 *
	 * @param messsge the messsge
	 */
	public InsufficientDataFoundUnableToProcess(String messsge){
		super(messsge);
	}
}
