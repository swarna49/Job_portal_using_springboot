package com.vcubejava.Job_Portal.service;

import java.util.List;

import com.vcubejava.Job_Portal.model.Jobportal;

public interface JobPortalService {
	 // Create a Job
    Jobportal createJob(Jobportal job);

    // Read All Jobs
    List<Jobportal> getAllJobs();

    // Read Job by ID
    Jobportal getJobById(int id);

    // Read Jobs by Location
    List<Jobportal> getJobsByLocation(String location);

    // Update Job
    Jobportal updateJob(int id, Jobportal job);

    // Delete Job
    void deleteJob(int id);


}
