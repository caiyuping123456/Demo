package org.example.JDKProxy;

import java.lang.reflect.Proxy;

public class test {
    public static void main(String[] args) {
         UserService userService = new UserServiceImpl();
         //使用JDK代理类
        UserService proxy = (UserService)Proxy.newProxyInstance(userService.getClass().getClassLoader(),
                userService.getClass().getInterfaces(),
                new UserProxyHandler(userService));
        proxy.show();
    }
}
