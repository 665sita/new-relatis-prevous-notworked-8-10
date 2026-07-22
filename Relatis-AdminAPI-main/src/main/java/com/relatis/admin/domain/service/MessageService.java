package com.relatis.admin.domain.service;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private final MessageSource messageSource;

    public MessageService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String getMessage(String code, Object[] args, Locale locale) {
        Locale effectiveLocale = locale != null ? locale : LocaleContextHolder.getLocale();
        return messageSource.getMessage(code, args, effectiveLocale);
    }
}
