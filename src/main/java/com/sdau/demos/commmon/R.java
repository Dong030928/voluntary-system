package com.sdau.demos.commmon;

import lombok.Data;

@Data
public class R<T> {

    private Integer status; //编码

    private String message;

    private T rows; //数据

    private long total;
    private Integer rank;

    public static <T> R<T> success(T object, long total) {
        R<T> r = new R<T>();
        r.rows = object;
        r.status = 200;
        r.message = "获取数据成功";
        r.total = total;
        return r;
    }
    public static <T> R<T> success(T object, long total, Integer rank) {
        R<T> r = new R<T>();
        r.rows = object;
        r.status = 200;
        r.message = "获取数据成功";
        r.total = total;
        r.rank = rank;
        return r;
    }
    public static <T> R<T> success(T object) {
        R<T> r = new R<T>();
        r.rows = object;
        r.status = 200;
        r.message = "获取数据成功";
        //r.total = total;
        return r;
    }
    public static <T> R<T> error(String msg) {
        R<T> r = new R<T>();
        r.message = msg;
        r.status = 0;
        return r;
    }
}
