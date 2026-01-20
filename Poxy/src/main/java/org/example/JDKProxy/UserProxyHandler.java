package org.example.JDKProxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class UserProxyHandler implements InvocationHandler {

    private Object target;

    public UserProxyHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        System.out.println("JDK动态代理：先打开电视");
        Object object = method.invoke(target, args);
        System.out.println("JDK动态代理：关闭电视");
        return object;
    }
}
