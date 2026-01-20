package org.example.staticProxy;

public class Test {
    public static void main( String[] args ) {
        UserService userService = new UserServiceImpl();
        UserProxy userProxy = new UserProxy(userService);
        userProxy.show();
    }
}
