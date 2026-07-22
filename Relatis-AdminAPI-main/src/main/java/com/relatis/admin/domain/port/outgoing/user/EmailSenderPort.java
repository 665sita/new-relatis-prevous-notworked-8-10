package com.relatis.admin.domain.port.outgoing.user;

import jakarta.mail.MessagingException;

public interface EmailSenderPort {

	public void sendMail(String toMail, String emailBody, String emailSub) throws MessagingException;
}
