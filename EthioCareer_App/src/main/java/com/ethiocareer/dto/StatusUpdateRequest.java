package com.ethiocareer.dto;
import com.ethiocareer.entity.ApplicationStatus;
public class StatusUpdateRequest {
private ApplicationStatus applicationStatus;
public StatusUpdateRequest() {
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
