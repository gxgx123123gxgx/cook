package com.it.demo.common;
/*
*基于threadLocal封装的工具类 相当于一个管道 一个域，用于用户保持和获取当前登录用户id
* */
public class BaseContext {
    private static ThreadLocal<Long> threadLocal=new ThreadLocal<>();
    private static ThreadLocal<Long> adminthreadLocal=new ThreadLocal<>();
    public static void setCurrentuId(Long id){
        threadLocal.set(id);
    }
    public static Long getCurrentuId(){
        return threadLocal.get();
    }
    public static void setCurrentaId(Long id){
        adminthreadLocal.set(id);
    }
    public static Long getCurrentaId(){
        return adminthreadLocal.get();
    }
}
