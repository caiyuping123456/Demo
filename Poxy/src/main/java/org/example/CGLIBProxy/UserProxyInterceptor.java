package org.example.CGLIBProxy;

import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import java.lang.reflect.Method;

public class UserProxyInterceptor implements MethodInterceptor {
    @Override
    public Object intercept(Object o, Method method, Object[] objects, MethodProxy methodProxy) throws Throwable {
        System.out.println("CGLIB代理：先打开电视");
        Object object = methodProxy.invokeSuper(o, objects);
        System.out.println("CGLIB代理：关闭电视");
        return object;
    }
}
