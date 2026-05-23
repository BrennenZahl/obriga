package com.xaglo.controller;
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory;
import com.xaglo.model.Obligation;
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
//@RestController  
//@RequestMapping("/show")
public class ImmediateController {

    private static final Logger log = LoggerFactory.getLogger(ImmediateController.class);
    
    private final IObligationService obligationService;

    @Autowired
    public ImmediateController(IObligationService obligationService) {
        this.obligationService = obligationService;
    }

    @GetMapping("/show")
    public String findObligation(Model model) {
    	/* May 20th, 2026 */
	if( model == null )
	{
		String fourOhFour = "no_obligation";
	  	return fourOhFour;
	}	
      	if (model != null )
	{
		System.out.println("\tImmediateController >> findObligation, " + model.toString() ); 
	}
		 		 
	// May 20th, 2026;
	int rows = obligationService.getTheCurrentRowCount();
	
	java.util.List<Obligation> obligation = (List<Obligation>) obligationService.findAll();
	
	model.addAttribute("obligations", obligation);
	
	log.info(">> org.springframework.ui.Model invoked addAttribute...");	
	
	System.out.println("\tImmediateController >> found "+rows+" rows."); 
	
	// May 21th, 2026
	return "show";
   }

}

