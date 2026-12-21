package gov.nic.uwp.webservice.manager.Impl;

import gov.nic.uwp.webservice.manager.SmsEmailRequestProcessorManager;
import gov.nic.uwp.webservice.pojo.DraftMails;
import gov.nic.uwp.webservice.pojo.DraftSms;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;

public class SmsEmailRequestProcessorManagerImpl implements SmsEmailRequestProcessorManager {

	@Autowired
	private SessionFactory sessionFactory;

	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	@Override
	public Integer saveSmsRequestToProcessQueueInDataBase(DraftSms draftSms) {
		Session session = null;
		Transaction transaction = null;
		Integer smsReferenceId=null;
		try {
			session = sessionFactory.openSession();
			transaction = session.beginTransaction();
			smsReferenceId=(Integer) session.save(draftSms);
			System.out.println("smsReferenceId#" + smsReferenceId);
			transaction.commit();
			return smsReferenceId;
		} catch (HibernateException he) {
				he.printStackTrace();
				transaction.rollback();
				return null;	//failed to save objects into DB returning null
		} finally {//end catch
			try {
				if (session != null && session.isOpen()) {
					session.close();
				}

			} catch (Exception e) {
				e.printStackTrace();
			}//end finally catch

		}// End finally
	}

	@Override
	public Integer saveEmailRequestToProcessQueueInDataBase(DraftMails draftMails) {
		Session session = null;
		Transaction transaction = null;
		Integer emailReferenceId=null;
		try {
			session = sessionFactory.openSession();
			transaction = session.beginTransaction();
			emailReferenceId=(Integer) session.save(draftMails);
			System.out.println("EmailReferenceId#" + emailReferenceId);
			transaction.commit();
			return emailReferenceId;
		} catch (HibernateException he) {
				he.printStackTrace();
				transaction.rollback();
				return null;	//failed to save objects into DB returning null
		} finally {//end catch
			try {
				if (session != null && session.isOpen()) {
					session.close();
				}

			} catch (Exception e) {
				e.printStackTrace();
			}//end finally catch

		}// End finally
	}

}
