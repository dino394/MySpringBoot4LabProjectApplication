package com.inspirecamp7.myspringboot4lab.runner;

import com.inspirecamp7.myspringboot4lab.properties.MyPropProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements CommandLineRunner {

    private static final Logger logger =
            LoggerFactory.getLogger(MyPropRunner.class);

    @Autowired
    private MyPropProperties myPropProperties;

    @Override
    public void run(String... args) throws Exception {

        logger.info("username: {}", myPropProperties.getUsername());
        logger.debug("port: {}", myPropProperties.getPort());

        System.out.println("확인용 username: " + myPropProperties.getUsername());
        System.out.println("확인용 port: " + myPropProperties.getPort());
    }
}