package io.github.wenloong.monster.stack.core.util;

import io.github.wenloong.monster.stack.core.error.BaseErrorCode;
import io.github.wenloong.monster.stack.core.error.BizException;

public class Assert {

    public static void notNull(Object obj, String field) {
        if (obj == null) {
            throw new BizException(BaseErrorCode.VALIDATION_FAILED, field);
        }
    }

    public static void isTrue(boolean condition, String msg) {
        if (!condition) {
            throw new BizException(BaseErrorCode.UNKNOWN_ERROR, msg);
        }
    }
}