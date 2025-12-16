package com.ninza.hrm.apiemployeeTest;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.ninza.hrm.api.PojoClasses.EmployeePOJO;
import com.ninza.hrm.api.PojoClasses.ProjectPojo;
import com.ninza.hrm.api.genericUtility.FileUtility;
import com.ninza.hrm.api.genericUtility.JavaUtility;
import com.ninza.hrm.contants.endpoints.IEndPoint;

import io.restassured.http.ContentType;

public class EmployeeTestWithUtility {

	@Test
	public void addEmployeeTest() {
		//crete an object to pojo
				
		JavaUtility jlib= new JavaUtility();
		FileUtility flib = new FileUtility();
		String BASEURI =flib.getDataFromPropertyFile("BASEUri");
		
				String projectName="Airtel_"+jlib.getRandomeNumber();
				String username="user_"+jlib.getRandomeNumber();
						
				
				
				//API-01 add a project inside the server
				ProjectPojo pobj= new ProjectPojo(projectName,"created","afshan","0");
				
				
				  given()
				.contentType(ContentType.JSON)
				.body(pobj)
						.when()
						.post(BASEURI+IEndPoint.ADD_PROJ)
				
						.then()
						
						.log().all();
						
			
				
			//API_2 add employee to same project
				
				
				EmployeePOJO epj=new EmployeePOJO("Architect", "18/09/2025", "afshan.mansuri01@gmail.com",
						username, 18,"9988776655" , projectName, "ROLE_EMPLOYEE", username);
				given()
				.contentType(ContentType.JSON)
				.body(epj)
						.when()
						.post(BASEURI+IEndPoint.ADDEmp)
				.then()
				.assertThat().statusCode(201)
				.assertThat().contentType(ContentType.JSON)
				.and()
				.time(Matchers.lessThan(4000l))
				
				.log().all();
				
				
				//verify emp name in database layer
				/*
				 * boolean flag= false;
				 * 
				 * Driver driver= new Driver(); DriverManager.registerDriver(driver); Connection
				 * con =DriverManager.getConnection("url","username","password");
				 * 
				 * ResultSet result= con.createStatement().executeQuery("select * from emp;");
				 * 
				 * while(result.next()){
				 * 
				 * if(result.getString(5).equals(username)) { flag =true; break;
				 *   
				 * } }
				 * 
				 * con.close();
				 * Assert.assertTrue(flag,"Project in dabase is not verified")
				 */
				
				
		
		
		
	}
	
	
}



