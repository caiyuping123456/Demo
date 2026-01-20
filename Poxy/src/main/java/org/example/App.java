package org.example;

import org.example.staticProxy.UserProxy;
import org.example.staticProxy.UserService;
import org.example.staticProxy.UserServiceImpl;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        UserService userService = new UserServiceImpl();
        UserProxy userProxy = new UserProxy(userService);
        userProxy.show();
    }
}

