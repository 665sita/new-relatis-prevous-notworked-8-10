package com.relatis.admin.infrastructure.util;

import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import com.relatis.admin.domain.port.outgoing.user.EmailSenderPort;
import com.relatis.admin.infrastructure.configuration.email.EmailConfiguration;

import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;

@Component
public class EmailSender implements EmailSenderPort {

	private static final Logger logger = LoggerFactory.getLogger(EmailSender.class);

	EmailConfiguration emailConfiguration;

	public EmailSender(EmailConfiguration emailConfiguration) {
        this.emailConfiguration = emailConfiguration;
    }

	public void sendMail(String toMail, String emailBody, String emailSub) throws MessagingException {

		System.setProperty("mail.smtp.ssl.protocols", "TLSv1.2");

		String fromMail = emailConfiguration.getFromMail();

		String password = emailConfiguration.getMailPassword();
		String port = emailConfiguration.getMailPort();
		String host = emailConfiguration.getMailHost();
		boolean ssl = emailConfiguration.getMailProtocol().equalsIgnoreCase("ssl");

		JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
		Properties props = mailSender.getJavaMailProperties();
		MimeMessage message = null;

		if (ssl) {

			props.put("mail.smtp.socketFactory.port", port);
			props.put("mail.smtp.socketFactory.fallback", "false");
			props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
			props.put("mail.smtp.auth", "true");
			props.put("mail.smtp.host", host);
			props.put("mail.smtp.port", 465);
			props.put("mail.debug", "true");
			props.put("mail.smtp.ssl.enable", "true");

			Session session = Session.getInstance(props, new jakarta.mail.Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(fromMail, password);
				}
			});

			// Create MimeMessage object
			message = new MimeMessage(session);
			// Set the Senders mail to From

		} else {

			mailSender.setHost(host);
			mailSender.setPort(Integer.valueOf(port));

			mailSender.setUsername(fromMail);
			mailSender.setPassword(password);

			props.put("mail.smtp.auth", "true");
			props.put("mail.smtp.starttls.enable", "true");
			props.put("mail.debug", "true");

			message = mailSender.createMimeMessage();
		}
		MimeMessageHelper helper = new MimeMessageHelper(message, true);
		helper.setFrom(fromMail);
		helper.setTo(toMail);
		helper.setSubject(emailSub);
		helper.setText(emailBody, true);
		mailSender.send(message);
		logger.info("Mail Sent Successfully");

	}

}
