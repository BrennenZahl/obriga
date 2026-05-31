package com.xaglo.service;

import com.xaglo.model.CurrentObligation;

import java.util.List;

public interface IObligationService {

public List<CurrentObligation> findAll();
	
public int getTheCurrentRowCount( );
	
}

