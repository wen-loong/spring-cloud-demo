package io.github.wenloong.monster.stack.core.error;

public interface ErrorCode {
    /**
     * 全局唯一错误码
     */
    String code();

    /**
     * 国际化 key（由 i18n 模块解析）
     */
    String messageKey();
}
