package gov.nic.uwp.webservice.pojo.model;

public interface SMSConfigurationConstants {




	//public static final String SMS_GATEWAY_URL = "https://smpp8.sms24hours.com/SMSApi/send";
	public static final String SMS_OTP_GATEWAY_URL = "https://smpp8.sms24hours.com/SMSApi/send";
	
	//public static final String SMS_GATEWAY_URL = "https://smsgw.sms.gov.in/failsafe/HttpLink";
	//public static final String SMS_GATEWAY_URL = "http://smsgw72.nic.in/sendsms_nic/sendmsg.php"; //HTTP should only be used for testing. HTTPS should be used on production

	public static final String SMS_GATEWAY_USER_NAME = "molessp";
	public static final String SMS_GATEWAY_PASSWORD = "uzSEmTHj";
	//public static final String SMS_OTP_GATEWAY_USER_NAME = "labourreturn.otp";
	//public static final String SMS_OTP_GATEWAY_PASSWORD = "K%21ieMWC%252h";
	public static final String SMS_OTP_GATEWAY_USER_NAME = "molessp";
	public static final String SMS_OTP_GATEWAY_PASSWORD = "uzSEmTHj";
	public static final String SMS_OTP_GATEWAY_SENDER = "MOLSSP";
	public static final String SMS_GATEWAY_SENDER = "MOLSSP";
	public static final String DLT_ENTITY_ID = "1001084907699200581";
	public static final String DLT_TEMPLATE_ID = "TEM188123925435533";
	
/////// New SMS vender details
	public static final String SMS_GATEWAY_URL = "http://sms.mishtel.net/api/mt/SendSMS";
	public static final String SMS_GATEWAY_URL_alt = "https://117.250.131.132/SMSAPI/webresources/CreateSMSCampaignGet";
	//public static final String SMS_GATEWAY_APIKEY = "PNpFIpjjz0agWuzgTjsc9Q";
	//public static final String SMS_GATEWAY_APIKEY_SSP = "F5Gk6e2N6kCTBUFLeBQT8w";
	//public static final String SMS_GATEWAY_APIKEY_PENCIL = "hK6Bshwa5kOK40HmcfPegw";
	public static final String SMS_GATEWAY_APIKEY = "cH6y66PaZkaMflqIUkbwPQ";
	
	public static final String SMS_GATEWAY_APIKEY_ALT = "RFeKjfN5QuCK08oF43vySJFNC";
	

	public static final String SMS_GATEWAY_SAMADHAN = "Samadhan";
	public static final String SMS_GATEWAY_SSP = "Shramsuvidha";
	public static final String SMS_GATEWAY_PENCIL = "Pencil";
	
	/*
	 * Maximum character limits:
	 *
	 * For Single SMS:
	 *
	 * 		Bits in Character	|	Number of Maximum Allowed Characters
	 * 		7 bit characters	|	160
	 * 		8 bit characters	|	140
	 * 		16 bit characters	|	70
	 *
	 * For Concatenated SMS:
	 *
	 * 		Maximum number of segments per SMS	|	3	NOTE: The value 3 is based on the API documentation, however during testing it was found that the limit is higher
	 *
	 * 		Bits in Character	|	Number of Maximum Allowed Characters Per Segment	|	Total Number of Maximum Allowed Characters (Previous value * 3)
	 * 		7 bit characters	|	153													|	459
	 * 		8 bit characters	|	134													|	402
	 * 		16 bit characters	|	67													|	201
	 */

	public static final int SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE = 160;  //sms english=160, hindi=70
	public static final int SMS_MAXIMUM_CHARACTERS_FOR_SINGLE_MESSAGE_HINDI = 70;  //sms english=160, hindi=70 and if size increase then english = 155 and hindi=67
	//public static final int SMS_MAXIMUM_CHARACTERS_FOR_CONCATENATED_MESSAGE = 459; //This value is based on the SMS Gateway API documentation. However during testing it was found that the actual limit is higher.

	public static final int SMS_CONCAT_MULTIPLE_MESSAGES = 1;
}
