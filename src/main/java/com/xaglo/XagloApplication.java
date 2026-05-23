package com.xaglo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class XagloApplication extends SpringBootServletInitializer {
	
	static{ System.out.println("...XagloApplication"); }
	
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(XagloApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(XagloApplication.class, args);
    }
	
}