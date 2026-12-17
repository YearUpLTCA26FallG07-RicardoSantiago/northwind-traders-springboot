package com.pluralsight.northwind_traders_springboot;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.CommandLineRunner;

//@Component
public class ConsoleRunner implements CommandLineRunner {

    private ApplicationContext context;


    public ConsoleRunner(ApplicationContext context) {
        this.context = context;
    }


    @Override
    public void run(String... args) throws Exception {



    }
}
