package com.xaglo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeServeController {

    @GetMapping("/serve")
    public String serve() {
            return "እኔ አላዘዝኩህምን?";
	    //return "Have I not commanded you?";
    }

    @GetMapping("/courageous")
    public String courage( ){
	    return "Joshua 1:9.";
    }

}
