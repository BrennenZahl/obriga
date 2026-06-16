package com.xaglo.security;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class ErrorController {
	
	  private static final Logger log = LoggerFactory.getLogger(ErrorController.class);

    @GetMapping("/access-denied")
    public String getAccessDenied() {
		 log.info("<<ErrorController getAccessDenied()>>");
        return "error/403"; 
    }
}