package com.mani.springRestApi.controller;


import java.security.PublicKey;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mani.springRestApi.models.EmployModels;
import com.mani.springRestApi.server.EmployServer;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/employ")
public class EmployController {
	@Autowired
	EmployServer employService;

	
	@PostMapping("/save")
	public ResponseEntity<EmployModels> saveEmployModels(@RequestBody @Valid EmployModels employModels) {
		EmployModels savedEmploy =employService.SaveEmp(employModels);
		return ResponseEntity.status(HttpStatus.CREATED)
				             .header("info", "data saved succesfully")
				             .body(savedEmploy);
		 
		
	}
	@GetMapping("/getall")
	public ResponseEntity<List<EmployModels>> getAll(){
		List<EmployModels> employee = employService.getAllEmploy();
		return ResponseEntity.status(HttpStatus.OK)
	              .header("info", "data retieved succesfully")
	              .body(employee);
	}
   @GetMapping("/{id}") 
   public ResponseEntity<EmployModels> getById(@PathVariable Long id) {
		    EmployModels employ = employService.getById(id);
		    return ResponseEntity.ok(employ); // if not found, exception will be thrown
		}


   @DeleteMapping("/{id}")
   public ResponseEntity<Void> deleteById(@PathVariable Long id) {
       employService.deleteById(id);
       return ResponseEntity.noContent().build(); // 204 No Content
   }
   @PutMapping("/{id}")
   public ResponseEntity<EmployModels> updateEmploy(@PathVariable("id") Long id,@RequestBody EmployModels updateEmployDetails){
	   EmployModels emp = employService.updatedEmploy(id,updateEmployDetails);
	   return ResponseEntity.status(HttpStatus.OK)
			                .header("info", "update the data successfully")
			                .body(emp);
	   
   }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployModels> updateSpecificEmployee(@PathVariable("id") Long id, Map<String, Object> updateSpecificEmployeeDetails){
    	EmployModels employeee =  employService.updateSpecificEmployee(id,updateSpecificEmployeeDetails);
    	return ResponseEntity.status(HttpStatus.OK)
    	                     .header("info", "update the specific is success")
    	                     .body(employeee);
     }

    @GetMapping("/count")
    public ResponseEntity<Long> getCount(){
    	Long count =  employService.getEmpCount();
    	return ResponseEntity.status(HttpStatus.OK)
    			             .header("info", "get the count is successful")
    			             .body(count);
    }
    
    
    @PostMapping("/saveall")
    public ResponseEntity<List<EmployModels>> saveAll(@RequestBody List<EmployModels> saveAllEmploys){
    	List<EmployModels> employList = employService.saveAllEmp(saveAllEmploys);
    	return ResponseEntity.status(HttpStatus.CREATED)
    			             .header("info", "emplo list is saved suuccess")
    			             .body(employList);
    }
    
    
    @DeleteMapping("/all")
    public  ResponseEntity<Void> deleteAll(){
    	employService.deleteAllEmploy();
    	return ResponseEntity.noContent().build();
    }




}
   





