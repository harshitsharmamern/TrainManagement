package com.TrainManagement.demo.Entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.Data;

@Embeddable   // ✅ not @Entity
@Data
public class TrainClass {
	 @Embedded
	    @AttributeOverrides({
	        @AttributeOverride(name = "seatsAvailable", column = @Column(name = "ac_seats")),
	        @AttributeOverride(name = "price", column = @Column(name = "ac_price"))
	    })
	    private ClassInfo ac;

	    @Embedded
	    @AttributeOverrides({
	        @AttributeOverride(name = "seatsAvailable", column = @Column(name = "sleeper_seats")),
	        @AttributeOverride(name = "price", column = @Column(name = "sleeper_price"))
	    })
	    private ClassInfo sleeper;

	    @Embedded
	    @AttributeOverrides({
	        @AttributeOverride(name = "seatsAvailable", column = @Column(name = "general_seats")),
	        @AttributeOverride(name = "price", column = @Column(name = "general_price"))
	    })
	    private ClassInfo general;

}


