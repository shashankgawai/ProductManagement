package com.AadiJava22.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class product {

	@GeneratedValue
	@Id
	private Integer pid;
	    @NotBlank(message = "Please Enter Name ")
	private String name;
	
    @NotNull(message = "Please Enter Value")
	private Double price;
    
    
    @NotNull(message = "Please Enter Qty")
	private Integer quantity;
}
