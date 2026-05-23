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
@Table(name = "obligations")
public class Obligation {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	
    private Long id;
       
    /*The Defition*/
    //	private java.lang.Integer obid;
    //	private java.lang.Float balance;
    //	private java.time.LocalDate deadline;
    //	private java.lang.Boolean active;
    //	private java.lang.String note;
    private Integer population;
    private java.lang.String name;
    
    public Obligation() {
	System.out.println("\t>> Entered an (empty) \"Obligation\".");	
	return;
    }

    public Obligation(Long id, java.lang.String name, java.lang.Integer population) {
	System.out.println("\t>> Entering an \"Obligation\"...");	
        this.id = id;
        this.name = name;
        this.population = population;
	System.out.println("\t>> Exit \"Obligation\".");	
	return;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public java.lang.Integer getPopulation() {
		return this.population;
    }

    void setPopulation( final java.lang.Integer o ) {
	    this.population = o;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.id);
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
        }
        final Obligation other = (Obligation) obj;
        
	if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Obligation{");
        sb.append("id=").append(id);
        sb.append(", name='").append(name).append('\'');
        sb.append('}');
        return sb.toString();
    }
}


