package gov.nic.uwp.webservice.manager;

import gov.nic.uwp.webservice.pojo.DraftMails;
import gov.nic.uwp.webservice.pojo.DraftSms;

@net.bull.javamelody.MonitoredWithSpring
public interface SmsEmailRequestProcessorManager {
	
	public Integer saveSmsRequestToProcessQueueInDataBase(DraftSms draftSms);
	public Integer saveEmailRequestToProcessQueueInDataBase(DraftMails draftMails);
}
