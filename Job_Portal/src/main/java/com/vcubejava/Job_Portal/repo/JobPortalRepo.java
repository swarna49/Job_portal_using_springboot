package com.vcubejava.Job_Portal.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcubejava.Job_Portal.model.Jobportal;

@Repository
public interface JobPortalRepo extends JpaRepository <Jobportal,Integer>{
	
}

