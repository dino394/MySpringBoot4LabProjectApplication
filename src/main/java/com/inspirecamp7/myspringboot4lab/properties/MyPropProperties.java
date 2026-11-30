package com.inspirecamp7.myspringboot4lab.properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MyPropProperties {

    @Value("${myprop.username}")
    private String username;

    @Value("${myprop.port}")
    private int port;

    public String getUsername() {
        return username;
    }

    public int getPort() {
        return port;
    }
}