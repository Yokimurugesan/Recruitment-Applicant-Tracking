package com.day24.notification;

import org.springframework.stereotype.Component;

@Component
public class SingletonBean {

    public SingletonBean() {
        System.out.println("SingletonBean created");
    }
}
