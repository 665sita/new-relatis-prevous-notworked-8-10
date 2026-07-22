package com.relatis.admin.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Locale;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.ResourceBundleMessageSource;

class MessageServiceTest {

    @Test
    void resolvesLocalizedMessagesForSupportedLocale() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasenames("messages");
        MessageService messageService = new MessageService(messageSource);

        String subject = messageService.getMessage("email.reset.otp.subject", null, Locale.forLanguageTag("ta"));

        assertEquals("உங்கள் RELATISBase கடவுச்சொல் மீட்டமைப்பு OTP", subject);
    }
}
