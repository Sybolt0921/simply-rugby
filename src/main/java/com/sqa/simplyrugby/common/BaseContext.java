package com.sqa.simplyrugby.common;

public class BaseContext {

    private static final ThreadLocal<Long> USER_ID_THREAD_LOCAL = new ThreadLocal<>();

    public static void setUserIdThreadLocal(Long userId) {
        USER_ID_THREAD_LOCAL.set(userId);
    }

    public static Long getUserIdThreadLocal() {
        return USER_ID_THREAD_LOCAL.get();
    }

    public static void removeUserIdThreadLocal() {
        USER_ID_THREAD_LOCAL.remove();
    }
}