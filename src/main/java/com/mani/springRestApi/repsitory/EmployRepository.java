package com.mani.springRestApi.repsitory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mani.springRestApi.models.EmployModels;
@Repository
public interface EmployRepository extends JpaRepository<EmployModels, Long> {

	
}
