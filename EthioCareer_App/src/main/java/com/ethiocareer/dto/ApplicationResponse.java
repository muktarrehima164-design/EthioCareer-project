package com.ethiocareer.dto;
import com.ethiocareer.entity.ApplicationStatus;
import java.time.LocalDate;
public class ApplicationResponse {

private integer id;
private integer vacancyId;
private integer jobSeekerId;
private LocalDate applicationDate;
private ApplicationStatus applicationStatus;

public ApplicationResponse() {
}
public integer getId(){
return id;
}
public void setId(integer id) {
this.id = id;
}
public integer getvacancyId() {
return vacancyId;
}

public void setvacancyId(integer vacancyId) {
this.vacancyId = vacancyId;
}

public integer getJobSeekerId() {
return jobSeekerId;
}

public void setJobSeekerId(integer jobSeekerId) {
this.jobSeekerId = jobSeekerId;
}

public LocalDate getApplicationDate(){
return applicationDate;
}


public void setApplicationDate(LocalDate applicationDate) {
this.applicationDate = applicationDate;
}

public ApplicationStatus getApplicationStatus(){
return applicationStatus;
}
public void
setApplicationStatus(ApplicationStatus
applicationStatus) {
this.applicationStatus = applicationStatus;
}
}
