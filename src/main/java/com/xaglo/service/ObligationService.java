package com.xaglo.service;
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory;
import com.xaglo.model.CurrentObligation;
import com.xaglo.repository.ObligationRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ObligationService implements IObligationService {

    private final ObligationRepository repository;
    private static final Logger log = LoggerFactory.getLogger(ObligationService.class);
    
    @Autowired
    public ObligationService(ObligationRepository repository) {
	log.info("\tObligationService >> construction "); 
        this.repository = repository;
    }

    @Override
    public List<CurrentObligation> findAll() {
	log.info("\tObligationService >> findAll "); 
        
	List<CurrentObligation> repListed;

	repListed = (List<CurrentObligation>) repository.findAll();
    	
	unLoadTheList( repListed );
	
	return repListed;
    }
    
    private int unLoadTheList( List<CurrentObligation> list ){
	int lSz = -1;
	int where = 0;
	log.info("\tUnListed"); 
	if( list != null ) lSz = list.size();
	for (int s = 0; s < list.size(); s++ ) 
	{ 
		Object sObj = list.get(where);
		log.info( s + ": " + sObj);	
		where++;
	}	
	return lSz;
    }

	// May 20th, 2026
	public int getTheCurrentRowCount( ){

		java.util.ArrayList containsList = 
			(java.util.ArrayList) findAll();
		
		int size = containsList.size();
		
		log.info("\tObligationService found "+size+" in all... "); 

		return size;
	}
	
};

