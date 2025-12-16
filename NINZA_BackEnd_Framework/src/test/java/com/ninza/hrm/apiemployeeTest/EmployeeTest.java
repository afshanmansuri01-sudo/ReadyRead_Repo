package com.ninza.hrm.apiemployeeTest;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.ninza.hrm.api.PojoClasses.EmployeePOJO;
import com.ninza.hrm.api.PojoClasses.ProjectPojo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class EmployeeTest {

	@Test
	public void addEmployeeTest() {
		//crete an object to pojo
				Random random= new Random();
				int ranNum=random.nextInt(5000);
				String projectName="Airtel_"+ranNum;
				String username="user_"+ranNum;
						
				
				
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
				
				
				EmployeePOJO epj=new EmployeePOJO("Architect", "18/09/2025", "afshan.mansuri01@gmail.com",
						username, 18,"9988776655" , projectName, "ROLE_EMPLOYEE", username);
				given()
				.contentType(ContentType.JSON)
				.body(epj)
						.when()
						.post("http://49.249.28.218:8091/employees")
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
