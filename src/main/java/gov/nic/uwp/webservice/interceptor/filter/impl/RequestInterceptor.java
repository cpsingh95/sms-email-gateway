package gov.nic.uwp.webservice.interceptor.filter.impl;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.core.Context;
import javax.ws.rs.ext.Provider;

import org.apache.commons.validator.routines.InetAddressValidator;
import org.apache.log4j.Logger;
import org.glassfish.jersey.message.internal.ReaderWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.google.gson.Gson;

import gov.nic.uwp.webservice.exception.AccessDeniedForbiddenException;
import gov.nic.uwp.webservice.manager.WebServiceLogManager;
import gov.nic.uwp.webservice.pojo.WebserviceAuthenticatedIPAddress;
import gov.nic.uwp.webservice.pojo.WebserviceResourceAccessLog;

@Provider
public class RequestInterceptor implements ContainerRequestFilter,ContainerResponseFilter{

	private static final Logger logger = Logger.getLogger(RequestInterceptor.class);
	@SuppressWarnings("unused")
	/*----------------------------------------------------------------------------------*/
	/**/private static final Map<String,String>  listOfAuthenticatedIPAddressesUnmodifiable;
	/**/static {
	/**/Map<String,String>  tempMap=new LinkedHashMap<String,String>();
	/**/tempMap.put("NIC_PUBLIC_IP", "164.100.8.3");tempMap.put("NIC_LOCAL_IP", "10.21.178.206");
	/**/listOfAuthenticatedIPAddressesUnmodifiable = Collections.unmodifiableMap(tempMap);
	/**/}
	/*----------------------------------------------------------------------------------*/	
	@Context
    private HttpServletRequest httpServletRequest;
	@Autowired
	private WebServiceLogManager webServiceLogManager;
	private static String requestParameter;
	private static String responseGiven;
	
	
	
	public WebServiceLogManager getWebServiceLogManager() {
		return webServiceLogManager;
	}

	public void setWebServiceLogManager(WebServiceLogManager webServiceLogManager) {
		this.webServiceLogManager = webServiceLogManager;
	}

	@Override
	public void filter(ContainerRequestContext crc) throws IOException, AccessDeniedForbiddenException {
		String url=crc.getUriInfo().getAbsolutePath().toString();
		
		String ipAddress = httpServletRequest.getHeader("X-FORWARDED-FOR");
        if (ipAddress == null) {
                ipAddress = httpServletRequest.getRemoteAddr();
                //                System.out.println("2. "+request.getRemoteAddr());
        }
		
		//String ipAddress=httpServletRequest.getRemoteAddr();
		Boolean ipAddressInetAddressValidator = InetAddressValidator.getInstance().isValidInet4Address(ipAddress);
		System.out.println("media type#" + crc.getMediaType());
		String mediatype=null;
		if(crc.getMediaType().toString().contains("multipart")) {
			mediatype="multipart";
		}
		else {
			mediatype="others";
		}
		String methodName=crc.getRequest().getMethod();
		boolean isSecure=crc.getSecurityContext().isSecure();
		boolean isAsyncStarted=httpServletRequest.isAsyncStarted();
		boolean isRequestedSessionIdValid=httpServletRequest.isRequestedSessionIdValid();
		Date resourceCreationTime=new Date(httpServletRequest.getSession().getCreationTime());
		Date resourceLastAccessedTime=new Date(httpServletRequest.getSession().getLastAccessedTime());
		String authenticatedIpAddress_NIC_PUBLIC_IP=null;
		
		if(methodName.equalsIgnoreCase("POST") || methodName.equalsIgnoreCase("PUT")){
			String inputParameterRequest=readInputEntityStream(crc);
			if(mediatype.equals("multipart")) {
				setRequestParameter(crc.getMediaType().toString());
			}
			else {
				setRequestParameter(inputParameterRequest);
			}
			
		}
			
		if(methodName.equalsIgnoreCase("GET")){
			Map<String,String> queryParam=logQueryParameters(crc);
			setRequestParameter(new Gson().toJson(queryParam));
		}
		
		String clientIP_Address = null;
		boolean MobileAppAuthenticationURIfound=false;
		if(logger.isDebugEnabled()){
			logger.info("...................start Intercepting ReQuest.................................");
			logger.info("URI# " + url);
			logger.info("IP-address# " + ipAddress);
			logger.info("method name# " + methodName);
			logger.info("isSecure# " + isSecure);
			logger.info("Creation Time# " + resourceCreationTime);
			logger.info("Last Accessed Time# " + resourceLastAccessedTime);
			logger.info("isAsyncStarted# " + isAsyncStarted);
			logger.info("isRequestedSessionIdValid# " + isRequestedSessionIdValid);
			logger.info("...................END Intercepting ReQuest.................................");
		}
		if(ipAddressInetAddressValidator){
		//String ipAddressLIKE=prepareIPAddress(ipAddress);
		
		WebserviceAuthenticatedIPAddress webserviceAuthenticatedIPAddress=webServiceLogManager.retrieveWebserviceAuthenticatedIPAddress(ipAddress);
		if(logger.isDebugEnabled()){
			logger.info("webserviceAuthenticatedIPAddress# "+ webserviceAuthenticatedIPAddress);
		}
		if(webserviceAuthenticatedIPAddress!=null){
			authenticatedIpAddress_NIC_PUBLIC_IP=extractIPAddress(webserviceAuthenticatedIPAddress.getIpAddress());
			clientIP_Address=extractIPAddress(ipAddress);
			System.out.println("webserviceAuthenticatedIPAddress.getActiveOrInactiveStatus(): "+webserviceAuthenticatedIPAddress.getActiveOrInactiveStatus());
			if(webserviceAuthenticatedIPAddress.getActiveOrInactiveStatus()==false){
				throw new AccessDeniedForbiddenException("Access disabled!," + ipAddress + " is Inactive, Please request to Activate your IP");
			}
		}
		
		if(logger.isDebugEnabled()){
			logger.info("...................start next Intercepting ReQuest.................................");
			logger.info("clientIP_Address# " + clientIP_Address);
			logger.info("authenticatedIpAddress_NIC_PUBLIC_IP# " + authenticatedIpAddress_NIC_PUBLIC_IP);
			logger.info("...................END next Intercepting ReQuest.................................");
		}
		
		if(url.contains("public")){
		MobileAppAuthenticationURIfound=true;
		System.out.println("public : " +  MobileAppAuthenticationURIfound);
		}
		if(webserviceAuthenticatedIPAddress==null){
			if(MobileAppAuthenticationURIfound==true){
				if(logger.isDebugEnabled()){
					logger.info("Mobile Application consuming KYL URI");
				}
			}else
		throw new AccessDeniedForbiddenException("Access Denied!");
			}
		}
		else
			throw new AccessDeniedForbiddenException("Access Denied," + ipAddress + " is invalid internet protocol address");

	}

	@Override
	public void filter(ContainerRequestContext crc,	ContainerResponseContext response) throws IOException {
		String uri=crc.getUriInfo().getAbsolutePath().toString();
		//String ipAddress=httpServletRequest.getRemoteAddr();
		String ipAddress = httpServletRequest.getHeader("X-FORWARDED-FOR");
        if (ipAddress == null) {
                ipAddress = httpServletRequest.getRemoteAddr();
                //                System.out.println("2. "+request.getRemoteAddr());
        }
		String methodName=crc.getRequest().getMethod();
		boolean isSecure=crc.getSecurityContext().isSecure();
		boolean isAsyncStarted=httpServletRequest.isAsyncStarted();
		boolean isRequestedSessionIdValid=httpServletRequest.isRequestedSessionIdValid();
		Integer maxInactiveInterval=httpServletRequest.getSession().getMaxInactiveInterval();
		Date resourceCreationTime=new Date(httpServletRequest.getSession().getCreationTime());
		Date resourceLastAccessedTime=new Date(httpServletRequest.getSession().getLastAccessedTime());
		Integer reponseStatusCode=response.getStatus();
		String responseStatusInfo=response.getStatusInfo().getReasonPhrase();
		String responseClassName = null;
		setResponseGiven(new Gson().toJson(response.getEntity()));
		
		if(response.getEntity()!=null && response.getEntity().getClass()!=null){
			if(response.getEntity().getClass()!=null){
				if(response.getEntity().getClass().getName()!=null){
					responseClassName=response.getEntity().getClass().getName().toString();
			}
		}
		}
			else
				responseClassName="Exception Occured!";
				
		WebserviceResourceAccessLog webserviceResourceAccessLog=new WebserviceResourceAccessLog();
		webserviceResourceAccessLog.setUri(uri);
		webserviceResourceAccessLog.setIpAddress(ipAddress);
		webserviceResourceAccessLog.setIsAsyncStarted(isAsyncStarted);
		webserviceResourceAccessLog.setIsRequestedSessionIdValid(isRequestedSessionIdValid);
		webserviceResourceAccessLog.setIsSecure(isSecure);
		webserviceResourceAccessLog.setMaxInactiveInterval(maxInactiveInterval);
		webserviceResourceAccessLog.setMethodName(methodName);
		webserviceResourceAccessLog.setResourceAccessTime(resourceCreationTime);;
		webserviceResourceAccessLog.setResourceLastAccessedTime(resourceLastAccessedTime);
		webserviceResourceAccessLog.setResponseClassName(responseClassName);
		webserviceResourceAccessLog.setResponseStatusCode(reponseStatusCode);
		webserviceResourceAccessLog.setResponseStatusInfo(responseStatusInfo);
		webserviceResourceAccessLog.setRequestParameter(getRequestParameter());
		webserviceResourceAccessLog.setResponse(getResponseGiven());
				
		Boolean webServiceLogStatus=webServiceLogManager.saveWebserviceLog(webserviceResourceAccessLog);
		if(logger.isDebugEnabled()){
			logger.info("...................start Intercepting Response.................................");
			logger.info("URI# " + uri);
			logger.info("IP-address# " + ipAddress);
			logger.info("methodName# " + methodName);
			logger.info("reponse Status Code# " + reponseStatusCode);
			logger.info("response Status Info# " + responseStatusInfo);
			logger.info("response Class Name# " + responseClassName);
			logger.info("WebService Log Saving Status# " + webServiceLogStatus);
			//logger.info("Request Parameter# " + getRequestParameter());
			logger.info("Response Parameter# " + getResponseGiven());
			logger.info("...................END Intercepting Response.................................");
		}
		
	}
	
	
	private String extractIPAddress(String ipAddress){
		List<String> SplitIPAddress=new ArrayList<String>();
		StringBuilder ipToBeValidated=new StringBuilder();
		
		for (String ip : ipAddress.split("\\.")) {
			SplitIPAddress.add(ip);
		}
		
		ipToBeValidated.append(SplitIPAddress.get(0));
		ipToBeValidated.append(SplitIPAddress.get(1));
		ipToBeValidated.append(SplitIPAddress.get(2));
		ipToBeValidated.append(SplitIPAddress.get(3));
		
		return ipToBeValidated.toString();
		
	}
	
	@SuppressWarnings("unused")
	private String prepareIPAddress(String ipAddress){
		List<String> SplitIPAddress=new ArrayList<String>();
		StringBuilder ipToBePrepared=new StringBuilder();
		
		for (String ip : ipAddress.split("\\.")) {
			SplitIPAddress.add(ip);
		}
		
		ipToBePrepared.append(SplitIPAddress.get(0));
		ipToBePrepared.append(".");
		ipToBePrepared.append(SplitIPAddress.get(1));
		ipToBePrepared.append(".");
		ipToBePrepared.append(SplitIPAddress.get(2));
		ipToBePrepared.append(".");
		ipToBePrepared.append(SplitIPAddress.get(3));
		ipToBePrepared.append("%");
		
		return ipToBePrepared.toString();
		
	}
	
	private String readInputEntityStream(ContainerRequestContext requestContext)
    {
        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
        final InputStream inputStream = requestContext.getEntityStream();
        final StringBuilder builder = new StringBuilder();
        try
        {
            ReaderWriter.writeTo(inputStream, outStream);
            byte[] requestEntity = outStream.toByteArray();
            if (requestEntity.length == 0) {
                builder.append("");
            } else {
                builder.append(new String(requestEntity));
            }
            requestContext.setEntityStream(new ByteArrayInputStream(requestEntity) );
        } catch (IOException ex) {
        	logger.info("Exception occurred while reading entity stream :{}" + ex.getMessage());
        	return "Exception while capturing parameters";
        }
        return builder.toString();
    }
	
	private Map<String,String> logQueryParameters(ContainerRequestContext crc) {
        Iterator<String> iterator = crc.getUriInfo().getQueryParameters().keySet().iterator();
        /*MultivaluedMap<String, String> mmv=crc.getUriInfo().getQueryParameters();
        logger.info("To Log Query Param Values" + mmv.values());*/
        String name = null,value=null;
        Map<String,String> queryParam=new HashMap<String,String>();
        while (iterator.hasNext()) {
            name = (String) iterator.next();
            List<String> obj = crc.getUriInfo().getQueryParameters().get(name);
            value = null;
            if(null != obj && obj.size() > 0) {
                value = obj.get(0);
            }
            queryParam.put(name, value);
            logger.info("Query Parameter Name: {}, Value :{}" +  name + " " + value);
        }
		return queryParam;
    }
	
	
	public String getRequestParameter() {
		return requestParameter;
	}

	public void setRequestParameter(String requestParameter) {
		RequestInterceptor.requestParameter = requestParameter;
	}

	public String getResponseGiven() {
		return responseGiven;
	}

	public void setResponseGiven(String responseGiven) {
		RequestInterceptor.responseGiven = responseGiven;
	}


}
