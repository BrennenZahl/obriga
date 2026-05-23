package com.xaglo.service;

import com.xaglo.model.Obligation;

import java.util.List;

public interface IObligationService {

   public List<Obligation> findAll();
	
	// May 20th, 2026
	public int getTheCurrentRowCount( );
	
}

