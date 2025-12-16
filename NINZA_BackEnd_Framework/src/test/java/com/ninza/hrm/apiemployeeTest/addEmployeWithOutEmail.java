package com.ninza.hrm.apiemployeeTest;
import static io.restassured.RestAssured.*;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.ninza.hrm.api.PojoClasses.EmployeePOJO;
import com.ninza.hrm.api.PojoClasses.ProjectPojo;

import io.restassured.http.ContentType;


public class addEmployeWithOutEmail {
	@Test
	public void addEmployeeTest() throws InterruptedException {
		//crete an object to pojo
				Random random= new Random();
				int ranNum=random.nextInt(5000);
				String projectName="Airtel_"+ranNum;
				String username="user_"+ranNum;
					Thread.sleep(2000);	
				
				
				//API-01 add a project inside the server
				ProjectPojo pobj= new ProjectPojo(projectName,"created","afshan","0");
				
				
				  given()
				.contentType(ContentType.JSON)
				.body(pobj)
						.when()
						.post("http://49.249.28.218:8091/addProject")
				
						.then()
						
						.log().all();
						
			
				
			//API_2 add employee to same project
				
				
				EmployeePOJO epj=new EmployeePOJO("Architect", "18/09/2025","",
						username, 18,"9988776655" , projectName, "ROLE_EMPLOYEE", username);
				given()
				.contentType(ContentType.JSON)
				.body(epj)
						.when()
						.post("http://49.249.28.218:8091/employees")
				.then()
				.assertThat().statusCode(500)
				
				.assertThat().contentType(ContentType.JSON)
				
				
				.log().all();
				// its a negetive test case should give 500 internal server error
				;
				
				
}}
