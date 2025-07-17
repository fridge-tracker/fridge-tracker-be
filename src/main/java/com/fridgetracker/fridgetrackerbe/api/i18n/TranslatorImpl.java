package com.fridgetracker.fridgetrackerbe.api.i18n;

import com.fridgetracker.fridgetrackerbe.shared.Translator;
import lombok.RequiredArgsConstructor;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TranslatorImpl implements Translator {

    private final ResourceBundleMessageSource messageSource;

    @Override
    public String toLocale(String code) {
        var locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage(code, null, locale);
    }

}
