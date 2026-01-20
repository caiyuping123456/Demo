package org.example.staticProxy;

public class UserProxy implements UserService{

    private UserService userService;

    public UserProxy(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void show() {
        System.out.println("代理增强：先打开电视");
        userService.show();
        System.out.println("代理增强：关闭电视");

    }
}