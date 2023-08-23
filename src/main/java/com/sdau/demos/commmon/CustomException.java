package com.sdau.demos.commmon;

/**
 * 自定义业务类异常
 */
public class CustomException extends RuntimeException{
    /**
     * 构造方法
     * @param msg
     */
    public  CustomException(String msg){
        super(msg);
    }
}
