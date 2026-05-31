package com.xaglo.controller;
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory;
import com.xaglo.model.CurrentObligation;
import com.xaglo.service.ObligationService;
import com.xaglo.service.IObligationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
public class ImmediateController {

private final IObligationService obligationService;

private static final Logger log = LoggerFactory.getLogger(ImmediateController.class);
    

@Autowired
public ImmediateController(IObligationService obligationService) {
	this.obligationService = obligationService;
	return;
	}


@GetMapping("/obligations")
public String findObligation(Model model) {
	
	int rows = obligationService.getTheCurrentRowCount();
		
	java.util.List<CurrentObligation> currentObligations = (List<CurrentObligation>) obligationService.findAll();
	
	model.addAttribute("currentObligations", currentObligations);
	
	log.info(">> invoked:assigned "+rows+" row addAttribute...");	
		
	return "obligations";
  }

	
};

