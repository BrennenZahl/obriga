package com.xaglo.model;
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory;
import java.util.Objects;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "current_obligations")
public class CurrentObligation {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	
    	private java.lang.Integer obid;
    	private java.lang.Float balance;
    	private java.time.LocalDate deadline;
    	private java.lang.Boolean active;
    	private java.lang.String note;
	private java.lang.String name;
   	
	private static final Logger log = LoggerFactory.getLogger(CurrentObligation.class); 
	
    public CurrentObligation() {
	 log.info("\t>> Empty \"current_obligation\".");	
	 return;
    }

    public CurrentObligation( Integer obid, java.lang.String name, 
        java.lang.String note, java.time.LocalDate deadline, 
        java.lang.Float balance, java.lang.Boolean active ) {

	log.info("\t>> \"current_obligation\"("+
			obid + ", " +
			name + ", " +
			note + ", " +
			deadline + ", " +
			balance + ", " +
			active + ")."
			);	
	
	if( hasValidCurrentObligation( obid, name, deadline, balance, active, note ) )
	{
          this.name = name;

          this.note = note;

          this.obid = obid;

          this.balance = balance;

          this.deadline = deadline;	
          	
	  this.active = active;
	      
          log.info("\t>>Assigned \"current_obligation\"");
			 
	  return;
	}
	
	log.info("\t<<Exit constructor without assigning values");
   }

	
private boolean hasValidCurrentObligation(Integer obid, String name, java.time.LocalDate deadline, Float balance, Boolean active, String note){
    int valid = 0;

    boolean isValid = true;

    if( name == null || name.trim().equals("")) return false;
		 
    if( note == null || note.trim().equals("")) return false;
        
    if( obid == null || obid.toString().trim().equals("")) return false;

    if( balance == null || balance.toString().trim().equals("")) return false;
	
    if( deadline ==null || deadline.toString().trim().equals("")) return false;
    
    if( active ==null || active.toString().trim().equals("")) return false;
    
    return isValid;
}

	
    public Integer getObid() {
        return obid;
    }

    public void  setObid(java.lang.Integer obid){
	this.obid = obid;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public java.lang.String getNote(){
	return this.note;
    }

    public void setNote( java.lang.String  text ){
	this.note = text;
	return;
    }

    public java.lang.Float getBalance(){
	return this.balance;
    } 

    public void setBalance( java.lang.Float balance ){
	this.balance = balance;
    }

    public java.time.LocalDate getDeadline(){
	return this.deadline;
    }

    public void setDeadline( java.time.LocalDate deadline){
	this.deadline = deadline;
    }

    public java.lang.Boolean getActive(){
	return this.active;
    }

    public void setActive( java.lang.Boolean b ){
	this.active = b;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.obid);
        hash = 79 * hash + Objects.hashCode(this.name);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        };
        
	final CurrentObligation other = (CurrentObligation) obj;
        
	return Objects.equals(this.getObid(), other.getObid());
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("CurrentObligation{");
        sb.append("obid=").append(obid);
        sb.append(", name='").append(name);
	sb.append(", deadline= ").append(deadline);
	sb.append(", balance= ").append(balance);
	sb.append(", active= ").append(active);
	sb.append(", note= ").append(note);
        sb.append('}');
        return sb.toString();
    }
}



