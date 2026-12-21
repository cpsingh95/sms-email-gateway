package gov.nic.uwp.webservice.util;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

import org.apache.log4j.Logger;

import gov.nic.uwp.webservice.pojo.model.SMSConfigurationConstants;



public class SMSUtil {

	private static Logger logger = Logger.getLogger(SMSUtil.class);

	public static String sendMessage(String mobileNumber, String message,String dlt_template_id) {

		logger.info("Sending SMS");
		if(mobileNumber==null || mobileNumber.equals("919999999999") || mobileNumber.length()<10)
			return null;
//		System.out.println("Sending SMS "+mobileNumber+" "+message);
		try {

			String encodedSMSMessage = URLEncoder.encode(message.trim(), "ISO-8859-1");

			//TODO: Handle double character spaces e.g. curly bracket characters
			int messageLength = encodedSMSMessage.length();
			String smsGateWayHTTPSAPIString;
			
			if(messageLength <= SMSConfigurationConstants.SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE) {

				smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
						+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID+"&dltTemplateId="+dlt_template_id;
			}
			else {

				smsGateWayHTTPSAPIString =  SMSConfigurationConstants.SMS_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER +"&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID+" &dltTemplateId="+dlt_template_id +"&concat="
						+ SMSConfigurationConstants.SMS_CONCAT_MULTIPLE_MESSAGES;
			}
			//System.out.println(smsGateWayHTTPSAPIString);
			logger.debug("SMS Gateway connection string  >>>" + smsGateWayHTTPSAPIString + "<<<");

			String result = makeHTTPSConnection(smsGateWayHTTPSAPIString, 60000);

			logger.debug("SMS Result >>>" + result + "<<<");

			if(result == null || result.isEmpty()) {

				logger.error("Cannot connect to the SMS Gateway.");
			}

			return result;
		}
		catch (Exception e) {

			//TODO: Handle the error case, so that SMS messages are not lost.
			e.printStackTrace();
		}

		return null;
	}
	
	public static String sendMessage(String mobileNumber, String message) {

		logger.info("Sending SMS");
		if(mobileNumber==null || mobileNumber.equals("919999999999") || mobileNumber.length()<10)
			return null;
//		System.out.println("Sending SMS "+mobileNumber+" "+message);
		try {

			String encodedSMSMessage = URLEncoder.encode(message.trim(), "ISO-8859-1");

			//TODO: Handle double character spaces e.g. curly bracket characters
			int messageLength = encodedSMSMessage.length();
			String smsGateWayHTTPSAPIString;

			if(messageLength <= SMSConfigurationConstants.SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE) {

				smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
						+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID;
			}
			else {

				smsGateWayHTTPSAPIString =  SMSConfigurationConstants.SMS_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER +"&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID +"&concat="
						+ SMSConfigurationConstants.SMS_CONCAT_MULTIPLE_MESSAGES;
			}
			//System.out.println(smsGateWayHTTPSAPIString);
			logger.debug("SMS Gateway connection string  >>>" + smsGateWayHTTPSAPIString + "<<<");

			String result = makeHTTPSConnection(smsGateWayHTTPSAPIString, 60000);

			logger.debug("SMS Result >>>" + result + "<<<");

			if(result == null || result.isEmpty()) {

				logger.error("Cannot connect to the SMS Gateway.");
			}

			return result;
		}
		catch (Exception e) {

			//TODO: Handle the error case, so that SMS messages are not lost.
			e.printStackTrace();
		}

		return null;
	}
	
	public static String sendMessage(String mobileNumber, String message,Integer languageHindiOrEnglish) {


		try {
			String encodedSMSMessage = URLEncoder.encode(message.trim(), "UTF-8");
			
			//TODO: Handle double character spaces e.g. curly bracket characters
			int messageLength = encodedSMSMessage.length();
			String smsGateWayHTTPSAPIString;
			

			if(messageLength <= SMSConfigurationConstants.SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE) {

				smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
						+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID;
						if(languageHindiOrEnglish.equals(2)){
								smsGateWayHTTPSAPIString= smsGateWayHTTPSAPIString.concat("&msgType=UC");
						}
			}
			else {

				smsGateWayHTTPSAPIString =  SMSConfigurationConstants.SMS_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID
						+ "&concat="+ SMSConfigurationConstants.SMS_CONCAT_MULTIPLE_MESSAGES;
						
				if(languageHindiOrEnglish.equals(2)){
					smsGateWayHTTPSAPIString= smsGateWayHTTPSAPIString.concat("&msgType=UC");
				}
				
			}

			String result = makeHTTPSConnection(smsGateWayHTTPSAPIString, 60000);

			logger.debug("SMS Result >>>" + result + "<<<");

			if(result == null || result.isEmpty()) {

			logger.error("Cannot connect to the SMS Gateway.");
			}

			return result;
		}
		catch (Exception e) {

			//TODO: Handle the error case, so that SMS messages are not lost.
			e.printStackTrace();
		}

		return null;
	}
	
	/*
	public static String sendMessage(String mobileNumber, String message,Integer languageHindiOrEnglish,String dlt_template_id) {


		try {
			String encodedSMSMessage = URLEncoder.encode(message.trim(), "UTF-8");
			
			//TODO: Handle double character spaces e.g. curly bracket characters
			int messageLength = encodedSMSMessage.length();
			String smsGateWayHTTPSAPIString;
			

			if(messageLength <= SMSConfigurationConstants.SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE) {

				smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
						+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID+"&dltTemplateId="+dlt_template_id;
						if(languageHindiOrEnglish.equals(2)){
								smsGateWayHTTPSAPIString= smsGateWayHTTPSAPIString.concat("&msgType=UC");
						}
			}
			else {

				smsGateWayHTTPSAPIString =  SMSConfigurationConstants.SMS_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID+ "&dltTemplateId="+dlt_template_id
						+ "&concat="+ SMSConfigurationConstants.SMS_CONCAT_MULTIPLE_MESSAGES;
						
				if(languageHindiOrEnglish.equals(2)){
					smsGateWayHTTPSAPIString= smsGateWayHTTPSAPIString.concat("&msgType=UC");
				}
				
			}

			String result = makeHTTPSConnection(smsGateWayHTTPSAPIString, 60000);

			logger.debug("SMS Result >>>" + result + "<<<");

			if(result == null || result.isEmpty()) {

			logger.error("Cannot connect to the SMS Gateway.");
			}

			return result;
		}
		catch (Exception e) {

			//TODO: Handle the error case, so that SMS messages are not lost.
			e.printStackTrace();
		}

		return null;
	}
	*/
	
	public static String sendOTP(String mobileNumber, String message) {

		logger.info("Sending SMS");
		if(mobileNumber==null || mobileNumber.equals("919999999999") || mobileNumber.length()<10)
			return null;
		System.out.println("Sending SMS "+mobileNumber+" "+message);
		try {

			String encodedSMSMessage = URLEncoder.encode(message.trim(), "ISO-8859-1");

			//TODO: Handle double character spaces e.g. curly bracket characters
			int messageLength = encodedSMSMessage.length();
			String smsGateWayHTTPSAPIString;

			if(messageLength <= SMSConfigurationConstants.SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE) {

				smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_OTP_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
						+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID;
			}
			else {

				smsGateWayHTTPSAPIString =  SMSConfigurationConstants.SMS_OTP_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER +"&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID
						+"&concat="+ SMSConfigurationConstants.SMS_CONCAT_MULTIPLE_MESSAGES;
			}
			System.out.println(smsGateWayHTTPSAPIString);
			logger.debug("SMS Gateway connection string  >>>" + smsGateWayHTTPSAPIString + "<<<");

			String result = makeHTTPSConnection(smsGateWayHTTPSAPIString, 60000);

			logger.debug("SMS Result >>>" + result + "<<<");

			if(result == null || result.isEmpty()) {

				logger.error("Cannot connect to the SMS Gateway.");
			}

			return result;
		}
		catch (Exception e) {

			//TODO: Handle the error case, so that SMS messages are not lost.
			e.printStackTrace();
		}

		return null;
	}
	
	public static String sendOTP(String mobileNumber, String message,String dlt_template_id, String dataSourceAgencyName) {

		logger.info("Sending SMS");
		if(mobileNumber==null || mobileNumber.equals("919999999999") || mobileNumber.length()<10)
			return null;
		System.out.println("Sending SMS "+mobileNumber+" "+message);
		try {

			String encodedSMSMessage = URLEncoder.encode(message.trim(), "ISO-8859-1");

			//TODO: Handle double character spaces e.g. curly bracket characters
			int messageLength = encodedSMSMessage.length();
			String smsGateWayHTTPSAPIString;
			
			smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?apikey="
					+ SMSConfigurationConstants.SMS_GATEWAY_APIKEY 
					+ "&channel=Trans&DCS=0&flashsms=0&route=24"
					+"&text="+ encodedSMSMessage + "&number="+ mobileNumber 
					+ "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
					+ "&DLTTemplateId="+dlt_template_id;
			
			/*
			////Alt sms
			smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?ukey="
					+ SMSConfigurationConstants.SMS_GATEWAY_APIKEY_ALT 
					+ "&language=0&credittype=2&filetype=2"
					+ "&DLTTemplateId=0"
					+"&message= "+ encodedSMSMessage + "&msisdn="+ mobileNumber 
					+ "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
					;
			
			
			*/
			
			/*
			if(dataSourceAgencyName.equalsIgnoreCase(SMSConfigurationConstants.SMS_GATEWAY_SAMADHAN)) {
				System.out.println("-------------------SMS_GATEWAY_SAMADHAN-------------");
			smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?apikey="
					+ SMSConfigurationConstants.SMS_GATEWAY_APIKEY 
					+ "&channel=Trans&DCS=0&flashsms=0&route=24"
					+"&text="+ encodedSMSMessage + "&number="+ mobileNumber 
					+ "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
					+ "&DLTTemplateId="+dlt_template_id;
			}
			else if(dataSourceAgencyName.equalsIgnoreCase(SMSConfigurationConstants.SMS_GATEWAY_PENCIL)) {
				System.out.println("-------------------SMS_GATEWAY_PENCIL-------------");
			smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?apikey="
					+ SMSConfigurationConstants.SMS_GATEWAY_APIKEY_PENCIL 
					+ "&channel=Trans&DCS=0&flashsms=0&route=24"
					+"&text="+ encodedSMSMessage + "&number="+ mobileNumber 
					+ "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
					+ "&DLTTemplateId="+dlt_template_id;
			}
			else {
				System.out.println("-------------------SMS_GATEWAY_SSP-------------");
			smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_GATEWAY_URL + "?apikey="
					+ SMSConfigurationConstants.SMS_GATEWAY_APIKEY_SSP 
					+ "&channel=Trans&DCS=0&flashsms=0&route=24"
					+"&text="+ encodedSMSMessage + "&number="+ mobileNumber 
					+ "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
					+ "&DLTTemplateId="+dlt_template_id;
			}
			*/
			/*
			if(messageLength <= SMSConfigurationConstants.SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE) {

				smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_OTP_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
						+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID
						+ "&dltTemplateId="+dlt_template_id;
			}
			else {

				smsGateWayHTTPSAPIString =  SMSConfigurationConstants.SMS_OTP_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=text&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER +"&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID
						+ "&dltTemplateId="+dlt_template_id
						+"&concat="+ SMSConfigurationConstants.SMS_CONCAT_MULTIPLE_MESSAGES;
			}
			*/
			System.out.println(smsGateWayHTTPSAPIString);
			logger.debug("SMS Gateway connection string  >>>" + smsGateWayHTTPSAPIString + "<<<");

			String result = makeHTTPConnection(smsGateWayHTTPSAPIString, 60000);

			logger.debug("SMS Result >>>" + result + "<<<");

			if(result == null || result.isEmpty()) {

				logger.error("Cannot connect to the SMS Gateway.");
			}

			return result;
		}
		catch (Exception e) {

			//TODO: Handle the error case, so that SMS messages are not lost.
			e.printStackTrace();
		}

		return null;
	}
	
	public static String sendMessage(String mobileNumber, String message,Integer languageHindiOrEnglish,String dlt_template_id) {


		try {
			String encodedSMSMessage = URLEncoder.encode(message.trim(), "UTF-8");
			
			//TODO: Handle double character spaces e.g. curly bracket characters
			int messageLength = encodedSMSMessage.length();
			String smsGateWayHTTPSAPIString;
			

			if(messageLength <= SMSConfigurationConstants.SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE_HINDI) {

				smsGateWayHTTPSAPIString = SMSConfigurationConstants.SMS_OTP_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=unicode&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER
						+ "&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID
						+ "&dltTemplateId="+dlt_template_id;
			}
			else {

				smsGateWayHTTPSAPIString =  SMSConfigurationConstants.SMS_OTP_GATEWAY_URL + "?userid="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_USER_NAME + "&password="
						+ SMSConfigurationConstants.SMS_OTP_GATEWAY_PASSWORD + "&sendMethod=quick&msgType=unicode&duplicatecheck=true&output=json"+"&msg="
						+ encodedSMSMessage + "&mobile="
						+ mobileNumber + "&senderid=" + SMSConfigurationConstants.SMS_GATEWAY_SENDER +"&dltEntityId="+SMSConfigurationConstants.DLT_ENTITY_ID
						+ "&dltTemplateId="+dlt_template_id
						+"&concat="+ SMSConfigurationConstants.SMS_CONCAT_MULTIPLE_MESSAGES;
			}

			String result = makeHTTPSConnection(smsGateWayHTTPSAPIString, 60000);

			logger.debug("SMS Hindi Result >>>" + result + "<<<");

			if(result == null || result.isEmpty()) {

			logger.error("Cannot connect to the SMS Gateway Hindi.");
			}

			return result;
		}
		catch (Exception e) {

			//TODO: Handle the error case, so that SMS messages are not lost.
			e.printStackTrace();
		}

		return null;
	}

	private static String makeHTTPSConnection(String urlString, int connectTimeOut) {

		StringBuffer output = new StringBuffer();

		HttpURLConnection connection = null;



		BufferedReader reader = null;

		try {

			/*
			 * Verify the hostname of the certifiate manually since some domain names are missing from the SMS Gateway Certificate
			 */
			HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() {

				@Override
				public boolean verify(String hostname, SSLSession session) {

					//logger.debug("Hostname of SMS Gateway is >>>" + hostname + "<<< Peer Host >>>" + session.getPeerHost() + "<<<");

					List<String> allowedSMSGatewayHostNames = new ArrayList<String>();
					allowedSMSGatewayHostNames.add("172.105.53.247");
					//allowedSMSGatewayHostNames.add("smsgw.sms.gov.in");
					allowedSMSGatewayHostNames.add("smpp8.sms24hours.com");
					//allowedSMSGatewayHostNames.add("smsgw72.nic.in");

					if(allowedSMSGatewayHostNames.contains(hostname)) {

						return true;
					}

					logger.error("Hostname of SMS Gateway is >>>" + hostname + "<<< is not in the list of allowed host names, therefore not acceptable.");
					return false;
				}
			});

			URL url = new URL(urlString);
			connection = (HttpsURLConnection) url.openConnection();
			connection.setConnectTimeout(connectTimeOut);
			connection.setReadTimeout(connectTimeOut);

			reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

			String str;

			while ((str = reader.readLine()) != null) {
				output.append(str);
			}
		}
		catch (Exception e) {

			e.printStackTrace();
		}
		finally {

			try {

				reader.close();
				connection.disconnect();
			}
			catch (Exception e) {

				reader = null;
				connection = null;
			}
		}

		return output.toString();
	}

	private static String makeHTTPConnection(String urlString, int connectTimeOut) {

		StringBuffer output = new StringBuffer();
		HttpURLConnection connection = null;
		BufferedReader reader = null;

		try {

			/*
			 * Verify the hostname of the certifiate manually since some domain names are missing from the SMS Gateway Certificate
			 */

			URL url = new URL(urlString);
			connection = (HttpURLConnection) url.openConnection();
			connection.setConnectTimeout(connectTimeOut);
			connection.setReadTimeout(connectTimeOut);

			reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

			String str;

			while ((str = reader.readLine()) != null) {
				output.append(str);
			}
		}
		catch (Exception e) {

			e.printStackTrace();
		}
		finally {

			try {

				reader.close();
				connection.disconnect();
			}
			catch (Exception e) {

				reader = null;
				connection = null;
			}
		}

		return output.toString();
	}

	/*
	 * Test Method
	 * This can be executed on staging server using the following command from the classes directory (e.g. /opt/apache-tomcat-7.0.42/webapps/uwp/WEB-INF/classes)
	 * command: "java -cp ".:../lib/*" gov.nic.uwp.utils.SMSUtil"
	 */
	public static void main(String[] args) throws Exception {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		//System.out.println("***** SMS Util *****\n");

		//System.out.print("Enter Mobile Number: ");

		String mobileNumber = br.readLine();

		//System.out.print("Enter Message: ");

		String message = br.readLine();

		//System.out.println("\nSending message...\n");



		//SMSUtil.sendOTP(mobileNumber, message);

		//System.out.println("Result >>>" + result + "<<<");

		//System.out.println("Done.");
	}


}
