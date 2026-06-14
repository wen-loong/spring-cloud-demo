package io.github.wenloong.monster.stack.core.error;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ErrorCodeRegistry {

    private static final Map<String, ErrorCode> REGISTRY =
            new ConcurrentHashMap<>();

    public static void register(ErrorCode errorCode) {
        REGISTRY.put(errorCode.code(), errorCode);
    }

    public static ErrorCode get(String code) {
        return REGISTRY.get(code);
    }

    public static boolean contains(String code) {
        return REGISTRY.containsKey(code);
    }
}
