package com.ethiocareer.entity;
import jakarta.persistance.*;
import java.time.localDate;
@Entity
@table(name = "applications")
public class Application {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer applicationId;
private LocalDate
applicationDate;
@Enumerated(EnumType.STRING)
private ApplicationStatus
applicationStatus;
public Applivation() {
}
public Integer
getAppicationId() {
return applicationId;
}
public void 
setApplicationId(Integer appicationId){
this.applicationId = applicationId;
}
public LocalDate
getApplicationDate() {
return applicationDate = applicationDate;
}
public ApplicationStatus
getApplicationStatus(){
return applicationStatus;
}
public void
setApplicationStatus(ApplicationStatus applicationStatus) {
this.applicatiomStatus = applicationStatus; }
}

