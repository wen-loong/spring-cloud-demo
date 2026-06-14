package io.github.wenloong.monster.stack.core.error;

import java.util.Arrays;

public class BizException extends RuntimeException {

    private final ErrorCode errorCode;

    private final Object[] args;

    public BizException(ErrorCode errorCode, Object... args) {
        super(errorCode.code());
        this.errorCode = errorCode;
        this.args = args == null ? new Object[0] : args;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }

    public Object[] getArgs() {
        return args;
    }

    @Override
    public String toString() {
        return "BizException{" +
                "code=" + errorCode.code() +
                ", args=" + Arrays.toString(args) +
                '}';
    }

}