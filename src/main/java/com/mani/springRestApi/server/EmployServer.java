package com.mani.springRestApi.server;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mani.springRestApi.Exceptions.EmployNotFoundException;
import com.mani.springRestApi.models.EmployModels;
import com.mani.springRestApi.repsitory.EmployRepository;

@Service
public class EmployServer {

    @Autowired  
    private EmployRepository employRepository;

    public EmployModels SaveEmp(EmployModels employModels) {

        // 1. Name normalization
        String name = employModels.getName();
        if (name != null && !name.trim().isEmpty()) {
            name = name.trim();
            name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
            employModels.setName(name);
        } else {
            throw new RuntimeException("Name cannot be null or empty");
        }

        // 2. Department validation + normalization
        String dept = employModels.getDept();
        if (dept != null && !dept.trim().isEmpty()) {
            dept = dept.trim();

            if (dept.equalsIgnoreCase("DEV")) {
                dept = "DEV";
            } else if (dept.equalsIgnoreCase("TEST")) {
                dept = "TEST";
            } else if (dept.equalsIgnoreCase("HR")) {
                dept = "HR";
            } else {
                throw new RuntimeException("Department not valid. Allowed: DEV, TEST, HR");
            }

            employModels.setDept(dept);
        } else {
            throw new RuntimeException("Department cannot be null or empty");
        }

        // 3. Salary rules
        double salary = employModels.getSalary();

        // Bonus rule: if salary > 30000 → add 10%
        if (salary > 30000) {
            salary = salary + (salary * 0.10);
        }

        // PF deduction: 5%
        salary = salary - (salary * 0.05);

        // Tax deduction: 20%
        salary = salary - (salary * 0.20);

        employModels.setSalary(salary);

        // 4. Gender normalization
        String gender = employModels.getGender();
        if (gender != null && !gender.trim().isEmpty()) {
            gender = gender.trim();

            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("M")) {
                employModels.setGender("M");
            } else if (gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("F")) {
                employModels.setGender("F");
            } else {
                throw new RuntimeException("Gender not valid. Allowed: Male/Female or M/F");
            }
        } else {
            throw new RuntimeException("Gender cannot be null or empty");
        }

        // 5. Save to DB
        return employRepository.save(employModels);
    }

	public List<EmployModels> getAllEmploy() {
		List<EmployModels> employees = employRepository.findAll();
		return employees;
	}

	public EmployModels getById(long id) {
		Optional<EmployModels> optionalFind = employRepository.findById(id);
		return optionalFind.orElseThrow(()-> new EmployNotFoundException("the employ with"+id+"not found"));
		
	
	}

	public void deleteById(Long id) {
	    if (employRepository.existsById(id)) {
	        employRepository.deleteById(id);
	    } else {
	        throw new RuntimeException("Employee not found with id: " + id);
	    }
	}



	public EmployModels updatedEmploy(Long id, EmployModels updateEmployDetails) {
		Optional<EmployModels> optionalEmploy = employRepository.findById(id);
		EmployModels existEmploy = optionalEmploy.orElseThrow(
				()-> new RuntimeException("employ is not found with id "));
		existEmploy.setDept(updateEmployDetails.getDept());
		existEmploy.setGender(updateEmployDetails.getGender());
		existEmploy.setSalary(updateEmployDetails.getSalary());
		existEmploy.setName(updateEmployDetails.getName());
		return existEmploy;
	}

	public EmployModels updateSpecificEmployee(Long id, Map<String, Object> updateSpecificEmployeeDetails) {
		Optional<EmployModels > optional = employRepository.findById(id);
		EmployModels existEmp = optional.orElseThrow(()-> new RuntimeException("emplo is not fonudwith "+id));
		updateSpecificEmployeeDetails.forEach((k, v) -> 
		{
			switch (k) {
			case "name": existEmp.setName((String)v);
			             break;
			             
			case "salary": existEmp.setSalary((Double)v);
                           break;
			case "dept": existEmp.setDept((String)v);
                         break;
			case "gender": existEmp.setGender((String)v);
                           break;
			 	
			 
		 	
		 	default:
				throw new IllegalArgumentException("Unexpected value:  " +  k);
		 	}
		});
		return employRepository.save(existEmp);
	}

	public Long getEmpCount() {
		Long empCount = employRepository.count();
		return empCount;
	}

	public List<EmployModels> saveAllEmp(List<EmployModels> saveAllEmploys) {
		List<EmployModels> listOfEmploy = employRepository.saveAll(saveAllEmploys);
		return listOfEmploy;
	}

	public void deleteAllEmploy() {
	employRepository.deleteAll();
		
	}
	}


