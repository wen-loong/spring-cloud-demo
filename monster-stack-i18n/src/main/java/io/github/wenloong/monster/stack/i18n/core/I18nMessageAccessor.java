package io.github.wenloong.monster.stack.i18n.core;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

import java.util.Locale;

public class I18nMessageAccessor {

    private final MessageSource messageSource;

    public I18nMessageAccessor(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String get(String code, Object... args) {
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage(code, args, code, locale);
    }

    public String get(String code, Locale locale, Object... args) {
        return messageSource.getMessage(code, args, code, locale);
    }
}
