package com.ninza.hrm.api.PojoClasses;

public class ProjectPojo {
	
	String projectName;
	String status;
	String createdBy;
	String teamSize;
	private ProjectPojo() {}//this will help us for deserialization.
	
public ProjectPojo(String projectName,String status,String createdBy,String teamSize) {
		this.projectName= projectName;
		this.status= status;
		this.createdBy=createdBy;
		this.teamSize=teamSize;
		
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(String teamSize) {
		this.teamSize = teamSize;
	}
	
	

}
