package com.mani.springRestApi.models;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class EmployModels {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Positive(message = "Salary must be greater than 0")
private double salary;

@NotBlank(message = "Name cannot be blank")
@Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
private String name;

@NotBlank(message = "Department cannot be blank")
@Pattern(regexp = "^(IT|CSE|HR|Finance|Sales)$", 
         message = "Department must be IT, CSE, HR, Finance, or Sales")
private String dept;

@NotBlank(message = "Gender is required")
@Pattern(regexp = "^(Male|Female|Other)$", 
         message = "Gender must be Male, Female, or Other")
private String gender;
	public boolean existById() {
		// TODO Auto-generated method stub
		return false;
	}
	public void deleteById(Long id2) {
		// TODO Auto-generated method stub
		
	}
    


	

}
