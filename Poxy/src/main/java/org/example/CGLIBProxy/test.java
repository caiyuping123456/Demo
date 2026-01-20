package org.example.CGLIBProxy;

import net.sf.cglib.proxy.Enhancer;

public class test {
    public static void main(String[] args) {
        //创建字节码增强器
        Enhancer enhancer = new Enhancer();
        //告诉CGLIB需要代理哪个类
        enhancer.setSuperclass(UserServiceImpl.class);
        //设置回调函数
        enhancer.setCallback(new UserProxyInterceptor());
        //创建代理对象
        UserServiceImpl userService = (UserServiceImpl) enhancer.create();

        //调用
        userService.show();
    }
}
