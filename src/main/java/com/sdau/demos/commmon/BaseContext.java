package com.sdau.demos.commmon;


/**
 * 基于ThreadLocal封装工具类，用与保存和获取当前登录用户id
 */
public class BaseContext {
    private static ThreadLocal<Long> threadLocal = new InheritableThreadLocal<>();

    /**
     * 设置值
     *
     * @param id
     */
    public static void setThreadLocal(Long id) {
        threadLocal.set(id);
    }

    /**
     * 获取值
     *
     * @return
     */
    public static Long getThreadLocal() {
        return threadLocal.get();
    }

}
