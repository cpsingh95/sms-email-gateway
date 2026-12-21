/*
 * @Software Engineer Sushil Kumar Bhaskar
 * @Author SKBH
 * @Version SSDSV2.0
 * @Since Mar 4, 2016
 * @FileName EmailGateWayService.java
 * @ProjectFullName Shram Suvidha Data Sharing System
 * @ProjectName SSDS
 * @LeagalInfo  Copyright 2015 Shram Suvidha - Unified Portal for Labour and Employment  All Rights Reserved.
 * @Redistribution Redistribution and use in source and binary forms, with or without modification, are NOT permitted.
 */
package gov.nic.uwp.webservice.util;

import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.List;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.xml.bind.DatatypeConverter; // Java 7-safe Base64 - java.util.Base64 requires Java 8

import org.apache.log4j.Logger;

import gov.nic.uwp.webservice.pojo.AttachmentModel;

/**
 * The Class EmailGateWayService.
 */
public class EmailGateWayService {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(EmailGateWayService.class);

	private static final long MAX_ATTACHMENT_BYTES = 5L * 1024 * 1024; // keep in sync with validator

	private Properties readProperties() throws IOException, NoSuchAlgorithmException, KeyManagementException {
		InputStream emailPropertiesIS = EmailGateWayService.class.getResourceAsStream("/email.properties");
		Properties emailProperties = new Properties();
		emailProperties.load(emailPropertiesIS);
		return emailProperties;
	}

	public boolean sendEmail(String emailAddress, String subject, String body) {
		if (emailAddress == null || emailAddress.equals("")) {
			logger.info("Email cannot be sent, as email id is blank.");
			return false;
		}

		InputStream emailPropertiesIS = null;
		try {
			emailPropertiesIS = EmailGateWayService.class.getResourceAsStream("/email.properties");
			Properties emailProperties = new Properties();
			emailProperties.load(emailPropertiesIS);

			Session session = Session.getDefaultInstance(emailProperties);
			Transport transport = session.getTransport("smtp");
			InternetAddress addressFrom = new InternetAddress(emailProperties.getProperty("mail.smtp.user"));
			InternetAddress addressTo = new InternetAddress(emailAddress);
			Message emailMessage = new MimeMessage(session);

			emailMessage.setFrom(addressFrom);
			emailMessage.setRecipient(Message.RecipientType.TO, addressTo);
			emailMessage.setSubject(subject);
			emailMessage.setContent(body, "text/plain");
			emailMessage.saveChanges();

			transport.connect(emailProperties.getProperty("mail.smtp.user"), emailProperties.getProperty("mail.smtp.password"));
			transport.sendMessage(emailMessage, emailMessage.getAllRecipients());
			transport.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			try {
				if (emailPropertiesIS != null)
					emailPropertiesIS.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	public boolean sendOtpEmail(String emailAddress, String subject, String body) {
		if (emailAddress == null || emailAddress.equals("")) {
			logger.info("Email cannot be sent, as email id is blank.");
			return false;
		}

		InputStream emailPropertiesIS = null;
		try {
			emailPropertiesIS = EmailGateWayService.class.getResourceAsStream("/emailOtp.properties");
			Properties emailProperties = new Properties();
			emailProperties.load(emailPropertiesIS);

			Session session = Session.getDefaultInstance(emailProperties);
			Transport transport = session.getTransport("smtp");
			InternetAddress addressFrom = new InternetAddress(emailProperties.getProperty("mail.smtp.user"));
			InternetAddress addressTo = new InternetAddress(emailAddress);
			Message emailMessage = new MimeMessage(session);

			emailMessage.setFrom(addressFrom);
			emailMessage.setRecipient(Message.RecipientType.TO, addressTo);
			emailMessage.setSubject(subject);
			emailMessage.setContent(body, "text/plain");
			emailMessage.saveChanges();

			transport.connect(emailProperties.getProperty("mail.smtp.user"), emailProperties.getProperty("mail.smtp.password"));
			transport.sendMessage(emailMessage, emailMessage.getAllRecipients());
			transport.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			try {
				if (emailPropertiesIS != null)
					emailPropertiesIS.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * Send email as html content (TO/CC/BCC, no FROM override, no attachment).
	 */
	public boolean sendEmailAsHtmlContent(String TO, String CC, String BCC, String subject, String body, String contentType) {
		boolean bcc = false, cc = false, to = false;
		if (BCC != null && BCC.length() > 0) bcc = true;
		if (CC != null && CC.length() > 0) cc = true;
		if (TO != null && TO.length() > 0) to = true;
		if (!((subject != null && body != null && subject.length() > 0 && body.length() > 0) && (bcc || cc || to))) {
			logger.info("Email cannot be sent, as subject & body are blank.");
			return false;
		}

		InputStream emailPropertiesIS = null;
		try {
			emailPropertiesIS = EmailGateWayService.class.getResourceAsStream("/email.properties");
			Properties emailProperties = new Properties();
			emailProperties.load(emailPropertiesIS);
			Session session = Session.getDefaultInstance(emailProperties);
			Transport transport = session.getTransport("smtp");
			InternetAddress addressFrom = new InternetAddress(emailProperties.getProperty("mail.smtp.user"));
			Message emailMessage = new MimeMessage(session);

			if (to) {
				String addressTo = TO;
				emailMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(addressTo.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			if (cc) {
				String addressCC = CC;
				emailMessage.setRecipients(Message.RecipientType.CC, InternetAddress.parse(addressCC.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			if (bcc) {
				String addressBCC = BCC;
				emailMessage.addRecipients(Message.RecipientType.BCC, InternetAddress.parse(addressBCC.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			emailMessage.setFrom(addressFrom);
			emailMessage.setSubject(subject);
			emailMessage.setContent(body, contentType);
			emailMessage.saveChanges();

			transport.connect(emailProperties.getProperty("mail.smtp.user"), emailProperties.getProperty("mail.smtp.password"));
			transport.sendMessage(emailMessage, emailMessage.getAllRecipients());
			transport.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			try {
				if (emailPropertiesIS != null)
					emailPropertiesIS.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * Send email as html content, with a single raw byte[] attachment (legacy multipart-form-data flow).
	 */
	public boolean sendEmailAsHtmlContent(String TO, String CC, String BCC, String subject, String body, String contentType, byte[] attachment, String mimeType, String fileName) {
		boolean bcc = false, cc = false, to = false;
		if (BCC != null && BCC.length() > 0) bcc = true;
		if (CC != null && CC.length() > 0) cc = true;
		if (TO != null && TO.length() > 0) to = true;
		if (!((subject != null && body != null && subject.length() > 0 && body.length() > 0) && (bcc || cc || to))) {
			logger.info("Email cannot be sent, as subject & body are blank.");
			return false;
		}

		Multipart multipart = new MimeMultipart();
		if (attachment != null && attachment.length > 0) {
			try {
				ByteArrayDataSource datasource = new ByteArrayDataSource(attachment, mimeType);
				MimeBodyPart attachPart = new MimeBodyPart();
				attachPart.setDataHandler(new DataHandler(datasource));
				attachPart.setFileName(fileName);
				multipart.addBodyPart(attachPart);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		try {
			Properties emailProperties = readProperties();
			Session session = Session.getDefaultInstance(emailProperties);
			Transport transport = session.getTransport("smtp");
			InternetAddress addressFrom = new InternetAddress(emailProperties.getProperty("mail.smtp.user"));
			Message emailMessage = new MimeMessage(session);

			if (to) {
				String addressTo = TO;
				emailMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(addressTo.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			if (cc) {
				String addressCC = CC;
				emailMessage.setRecipients(Message.RecipientType.CC, InternetAddress.parse(addressCC.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			if (bcc) {
				String addressBCC = BCC;
				emailMessage.addRecipients(Message.RecipientType.BCC, InternetAddress.parse(addressBCC.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}

			MimeBodyPart messageBodyPart = new MimeBodyPart();
			emailMessage.setFrom(addressFrom);
			emailMessage.setSubject(subject);
			messageBodyPart.setContent(body, contentType);
			multipart.addBodyPart(messageBodyPart);
			emailMessage.setContent(multipart);
			emailMessage.saveChanges();

			transport.connect(emailProperties.getProperty("mail.smtp.user"), emailProperties.getProperty("mail.smtp.password"));
			transport.sendMessage(emailMessage, emailMessage.getAllRecipients());
			transport.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean sendBulkEmail(String emailAddress, String subject, String body, String cc) {
		if (emailAddress == null || emailAddress.equals("")) {
			return false;
		}
		InputStream emailPropertiesIS = null;
		try {
			Properties emailProperties = readProperties();
			Session session = Session.getDefaultInstance(emailProperties);
			Message emailMessage = new MimeMessage(session);
			InternetAddress addressFrom = new InternetAddress(emailProperties.getProperty("mail.smtp.user"));
			emailMessage.setFrom(addressFrom);
			emailMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailAddress, true));
			emailMessage.setRecipients(Message.RecipientType.CC, InternetAddress.parse(cc, true));

			emailMessage.setSubject(subject);
			emailMessage.setContent(body, "text/plain");
			emailMessage.saveChanges();

			Transport transport = session.getTransport("smtp");
			transport.connect(emailProperties.getProperty("mail.smtp.user"), emailProperties.getProperty("mail.smtp.password"));
			transport.sendMessage(emailMessage, emailMessage.getAllRecipients());
			transport.close();

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			try {
				if (emailPropertiesIS != null)
					emailPropertiesIS.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	private SSLSocketFactory getTrustedSSLSocketFactory() throws NoSuchAlgorithmException, KeyManagementException {
		SSLContext sslCont = SSLContext.getInstance("TLS");
		sslCont.init(null, getAllTrustManager(), null);
		return sslCont.getSocketFactory();
	}

	private static TrustManager[] getAllTrustManager() {
		return new TrustManager[] { new X509TrustManager() {
			@Override
			public void checkClientTrusted(java.security.cert.X509Certificate[] arg0, String arg1) throws CertificateException {
			}

			@Override
			public void checkServerTrusted(java.security.cert.X509Certificate[] arg0, String arg1) throws CertificateException {
			}

			@Override
			public java.security.cert.X509Certificate[] getAcceptedIssuers() {
				return null;
			}
		} };
	}

	/**
	 * Send email as html content, with explicit FROM and no attachments.
	 */
	public boolean sendEmailAsHtmlContent(String FROM, String TO, String CC, String BCC, String subject, String body, String contentType) {
		boolean bcc = false, cc = false, to = false, from = false;
		if (BCC != null && BCC.length() > 0) bcc = true;
		if (CC != null && CC.length() > 0) cc = true;
		if (TO != null && TO.length() > 0) to = true;
		if (FROM != null && FROM.length() > 0) from = true;
		if (!((subject != null && body != null && subject.length() > 0 && body.length() > 0) && (bcc || cc || to))) {
			logger.info("Email cannot be sent, as subject & body are blank.");
			return false;
		}
		if (!from) {
			logger.info("Email cannot be sent, as sender email id is blank.");
			return false;
		}

		InputStream emailPropertiesIS = null;
		try {
			emailPropertiesIS = EmailGateWayService.class.getResourceAsStream("/email.properties");
			Properties emailProperties = new Properties();
			emailProperties.load(emailPropertiesIS);
			Session session = Session.getDefaultInstance(emailProperties);
			Transport transport = session.getTransport("smtp");
			InternetAddress addressFrom = new InternetAddress(FROM);
			Message emailMessage = new MimeMessage(session);

			if (to) {
				String addressTo = TO;
				emailMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(addressTo.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			if (cc) {
				String addressCC = CC;
				emailMessage.setRecipients(Message.RecipientType.CC, InternetAddress.parse(addressCC.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			if (bcc) {
				String addressBCC = BCC;
				emailMessage.addRecipients(Message.RecipientType.BCC, InternetAddress.parse(addressBCC.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			emailMessage.setFrom(addressFrom);
			emailMessage.setSubject(subject);
			emailMessage.setContent(body, contentType);
			emailMessage.saveChanges();

			transport.connect(emailProperties.getProperty("mail.smtp.user"), emailProperties.getProperty("mail.smtp.password"));
			transport.sendMessage(emailMessage, emailMessage.getAllRecipients());
			transport.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			try {
				if (emailPropertiesIS != null)
					emailPropertiesIS.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * Send email as html content, with explicit FROM and PDF attachments (Base64-encoded).
	 * Java 7-safe: uses javax.xml.bind.DatatypeConverter instead of java.util.Base64 (Java 8+ only).
	 */
	public boolean sendEmailAsHtmlContent(String FROM, String TO, String CC, String BCC, String subject, String body,
			String contentType, List<AttachmentModel> attachments) {

		boolean bcc = false, cc = false, to = false, from = false;

		if (BCC != null && BCC.length() > 0) bcc = true;
		if (CC != null && CC.length() > 0) cc = true;
		if (TO != null && TO.length() > 0) to = true;
		if (FROM != null && FROM.length() > 0) from = true;

		if (!((subject != null && body != null && subject.length() > 0 && body.length() > 0) && (bcc || cc || to))) {
			logger.info("Email cannot be sent, as subject & body are blank.");
			return false;
		}
		if (!from) {
			logger.info("Email cannot be sent, as sender email id is blank.");
			return false;
		}

		InputStream emailPropertiesIS = null;
		Transport transport = null;
		logger.info("[sendEmailAsHtmlContent] start - to=" + TO + ", from=" + FROM
				+ ", attachmentCount=" + (attachments != null ? attachments.size() : 0));

		try {
			emailPropertiesIS = EmailGateWayService.class.getResourceAsStream("/email.properties");
			Properties emailProperties = new Properties();
			emailProperties.load(emailPropertiesIS);

			Session session = Session.getDefaultInstance(emailProperties);
			transport = session.getTransport("smtp");
			InternetAddress addressFrom = new InternetAddress(FROM);
			Message emailMessage = new MimeMessage(session);

			if (to) {
				emailMessage.setRecipients(Message.RecipientType.TO,
						InternetAddress.parse(TO.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			if (cc) {
				emailMessage.setRecipients(Message.RecipientType.CC,
						InternetAddress.parse(CC.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			if (bcc) {
				emailMessage.addRecipients(Message.RecipientType.BCC,
						InternetAddress.parse(BCC.replaceAll("\\'", "").replaceAll("\\`", ""), true));
			}
			emailMessage.setFrom(addressFrom);
			emailMessage.setSubject(subject);

			Multipart multipart = new MimeMultipart();
			MimeBodyPart bodyPart = new MimeBodyPart();
			bodyPart.setContent(body, contentType);
			multipart.addBodyPart(bodyPart);

			if (attachments != null) {
				for (AttachmentModel attachment : attachments) {
					try {
						if (attachment.getFileContent() == null || attachment.getFileContent().trim().isEmpty()) {
							logger.warn("[sendEmailAsHtmlContent] Skipping attachment with empty content: " + attachment.getFileName());
							continue;
						}

						byte[] pdfBytes;
						try {
							// Java 7-safe Base64 decode
							pdfBytes = DatatypeConverter.parseBase64Binary(attachment.getFileContent());
						} catch (IllegalArgumentException badBase64) {
							logger.error("[sendEmailAsHtmlContent] Invalid Base64 content for attachment "
									+ attachment.getFileName(), badBase64);
							return false;
						}

						if (pdfBytes.length > MAX_ATTACHMENT_BYTES) {
							logger.error("[sendEmailAsHtmlContent] Attachment " + attachment.getFileName()
									+ " exceeds max size (" + pdfBytes.length + " bytes)");
							return false;
						}

						MimeBodyPart attachmentPart = new MimeBodyPart();
						ByteArrayDataSource ds = new ByteArrayDataSource(pdfBytes, "application/pdf");
						attachmentPart.setDataHandler(new DataHandler(ds));
						attachmentPart.setFileName(attachment.getFileName());
						multipart.addBodyPart(attachmentPart);

					} catch (Throwable attachmentError) {
						logger.error("[sendEmailAsHtmlContent] Failed to process attachment: "
								+ attachment.getFileName(), attachmentError);
						return false;
					}
				}
			}

			emailMessage.setContent(multipart);
			emailMessage.saveChanges();

			transport.connect(emailProperties.getProperty("mail.smtp.user"), emailProperties.getProperty("mail.smtp.password"));
			transport.sendMessage(emailMessage, emailMessage.getAllRecipients());
			logger.info("[sendEmailAsHtmlContent] Email sent successfully to=" + TO);
			return true;

		} catch (Throwable e) {
			logger.error("[sendEmailAsHtmlContent] Failed to send email with attachment", e);
			return false;
		} finally {
			try {
				if (transport != null && transport.isConnected()) {
					transport.close();
				}
			} catch (Exception closeEx) {
				logger.error("[sendEmailAsHtmlContent] Error closing SMTP transport", closeEx);
			}
			try {
				if (emailPropertiesIS != null) emailPropertiesIS.close();
			} catch (IOException e) {
				logger.error("[sendEmailAsHtmlContent] Error closing email properties stream", e);
			}
		}
	}

	/**
	 * The main method.
	 */
	public static void main(String[] args) {
		EmailGateWayService emailGateWayService = new EmailGateWayService();
		emailGateWayService.sendEmailAsHtmlContent("avinash.kumar81@nic.in", "avinash.iete@gmail.com", null, "Test Email", "Test email hello for MOLE project. Please ignore.", "text/html");
	}
}