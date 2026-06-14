package io.github.wenloong.monster.stack.core.error;

public enum BaseErrorCode implements ErrorCode {

    UNKNOWN_ERROR("core.error.unknown"),
    VALIDATION_FAILED("core.validation.failed");

    private final String messageKey;

    BaseErrorCode(String messageKey) {
        this.messageKey = messageKey;
    }

    @Override
    public String code() {
        return name();
    }

    @Override
    public String messageKey() {
        return messageKey;
    }
}
