package com.vcubejava.Job_Portal.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="portal")
@Setter
@Getter
public class Jobportal {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int job_id;
	String job_title;
	String location;
	double salary;
	String company_name;
	LocalDate posted_date;
	
	
	

}
