package io.github.wenloong.monster.stack.i18n.exception;

import io.github.wenloong.monster.stack.core.error.BizException;
import io.github.wenloong.monster.stack.i18n.core.I18nMessageAccessor;

public class ExceptionMessageResolver {

    private final I18nMessageAccessor accessor;

    public ExceptionMessageResolver(I18nMessageAccessor accessor) {
        this.accessor = accessor;
    }

    public String resolve(BizException ex) {
        return accessor.get(ex.getErrorCode().code(), ex.getArgs());
    }
}