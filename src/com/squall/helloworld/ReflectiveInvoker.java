package com.squall.helloworld;

import java.lang.reflect.Method;

public class ReflectiveInvoker {
    public static String invoke(Object obj, String methodName) throws Exception {
        Method method = obj.getClass().getMethod(methodName);
        return (String) method.invoke(obj);
    }
}
