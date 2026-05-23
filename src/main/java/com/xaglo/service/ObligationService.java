package com.xaglo.service;
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory;
import com.xaglo.model.Obligation;
import com.xaglo.repository.ObligationRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ObligationService implements IObligationService {

    private final ObligationRepository repository;
   
	 @Autowired
    public ObligationService(ObligationRepository repository) {
		System.out.println("\tObligationService >> construction "); 
        this.repository = repository;
    }

    @Override
    public List<Obligation> findAll() {
	System.out.println("\tObligationService >> findAll "); 
        return (List<Obligation>) repository.findAll();
    }

	// May 20th, 2026
	public int getTheCurrentRowCount( ){
		java.util.ArrayList containsList = 
			(java.util.ArrayList) findAll();
		int size = containsList.size();
		return size;
	}
	
};

