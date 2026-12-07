package com.vcubejava.Job_Portal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcubejava.Job_Portal.model.Jobportal;
import com.vcubejava.Job_Portal.service.JobPortalService;

@RestController
@RequestMapping("/Jobportal")
public class JobPortalController {
	 @Autowired
	    JobPortalService jobPortalService;

	    @GetMapping("/hello")
	    public String hello() {
	        return "Welcome to Job Portal Application";
	    }

	    @PostMapping("/create")
	    public Jobportal createJob(@RequestBody Jobportal job) {
	        return jobPortalService.createJob(job);
	    }
	    @GetMapping("/all")
	    public List<Jobportal> getAllJobs() {
	        return jobPortalService.getAllJobs();
	    }
	    @GetMapping("/{id}")
	    public Jobportal getJobById(@PathVariable int id) {
	        return jobPortalService.getJobById(id);
	        
	    }
	    @DeleteMapping("/{id}")
	    public String deleteJob(@PathVariable int id) {
	        jobPortalService.deleteJob(id);
	        return "Job deleted successfully";
	    }
	    @PutMapping("/{id}")
	    public Jobportal updateJob(@PathVariable int id,
	                               @RequestBody Jobportal job) {

	        return jobPortalService.updateJob(id, job);
	    }
}
