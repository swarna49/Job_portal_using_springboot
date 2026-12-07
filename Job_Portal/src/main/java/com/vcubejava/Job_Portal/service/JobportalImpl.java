package com.vcubejava.Job_Portal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcubejava.Job_Portal.model.Jobportal;
import com.vcubejava.Job_Portal.repo.JobPortalRepo;

@Service
public class JobportalImpl implements JobPortalService {
    @Autowired
    JobPortalRepo jobPortalRepo;
	@Override
	public Jobportal createJob(Jobportal job) {
		// TODO Auto-generated method stub
		return jobPortalRepo.save(job);
	}

	@Override
	public List<Jobportal> getAllJobs() {
		// TODO Auto-generated method stub
		return jobPortalRepo.findAll();
	}

	@Override
	public Jobportal getJobById(int id) {
	    return jobPortalRepo.findById(id).orElse(null);
	}

	@Override
	public List<Jobportal> getJobsByLocation(String location) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Jobportal updateJob(int id, Jobportal job) {

	    Jobportal dbJobportal = getJobById(id);

	    dbJobportal.setJob_title(job.getJob_title());
	    dbJobportal.setLocation(job.getLocation());
	    dbJobportal.setSalary(job.getSalary());
	    dbJobportal.setCompany_name(job.getCompany_name());
	    dbJobportal.setPosted_date(job.getPosted_date());

	    return jobPortalRepo.save(dbJobportal);
	}

	@Override
	public void deleteJob(int id) {
	    jobPortalRepo.deleteById(id);
	}

	

}
