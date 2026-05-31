package com.xaglo.controller;

import com.xaglo.model.CurrentObligation;
import com.xaglo.service.IObligationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ExController {

    private final IObligationService iService;

    @Autowired
    public ExController(IObligationService iService) {
        this.iService = iService;
    }

    @GetMapping("/showObservations")
    public String findCities(Model model) {

        var observations = (List<CurrentObligation>) iService.findAll();

        model.addAttribute("observations", observations);
	
	// The path to the template;
        return "showObservations";
    }
}

