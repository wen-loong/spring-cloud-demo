package io.github.wenloong.monster.stack.i18n.autoconfigure;

import io.github.wenloong.monster.stack.i18n.core.I18nMessageAccessor;
import io.github.wenloong.monster.stack.i18n.core.MessageSourceAggregator;
import io.github.wenloong.monster.stack.i18n.core.MessageSourceContributor;
import io.github.wenloong.monster.stack.i18n.exception.ExceptionMessageResolver;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;

import java.util.List;

@AutoConfiguration
public class I18nAutoConfiguration {

    @Bean
    public MessageSource messageSource(List<MessageSourceContributor> contributors) {
        return new MessageSourceAggregator(contributors);
    }

    @Bean
    public I18nMessageAccessor accessor(MessageSource messageSource) {
        return new I18nMessageAccessor(messageSource);
    }

    @Bean
    public ExceptionMessageResolver resolver(I18nMessageAccessor accessor) {
        return new ExceptionMessageResolver(accessor);
    }
}