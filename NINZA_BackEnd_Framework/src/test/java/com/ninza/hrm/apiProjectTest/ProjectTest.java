package com.ninza.hrm.apiProjectTest;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.api.PojoClasses.ProjectPojo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProjectTest {
	
	ProjectPojo pobj;

@Test

public void addSingleProjectWithCreated() {
	//crete an object to pojo
		Random random= new Random();
		int ranNum=random.nextInt(5000);
		
		   String expmsg="Successfully Added";
		   String ProjectName="KIWI-nx"+ranNum;
		   
		 pobj= new ProjectPojo(ProjectName,"created","afshan","0");
		
		
	Response	resp =given()
		.contentType(ContentType.JSON)
		.body(pobj)
				.when()
				.post("http://49.249.28.218:8091/addProject");
				
	       resp.then()
				.assertThat().statusCode(201)
				.assertThat().time(Matchers.lessThan(4000l))
				.assertThat().contentType(ContentType.JSON)
				.log().all();
		
		//to capture the data from response body
	       String  actmsg = resp.jsonPath().get("msg");
	       //to validate this we will use the testng assert
	       Assert.assertEquals(expmsg, actmsg);
	       
	       // now also check/verify  the same project on database layer
			/*
			 * boolean flag= false;
			 * 
			 * Driver driver= new Driver(); DriverManager.registerDriver(driver); Connection
			 * con =DriverManager.getConnection("url","username","password"); ResultSet
			 * result= con.createStatement().executeQuery("select * from project;");
			 * while(result.next()){ if(result.getString(4).equals(ProjectName)) { flag =
			 * true; break;
			 * 
			 * } }
			 * 
			 * con.close();
			 */
}
	  @Test(dependsOnMethods="createSingleProject")
	  public void createduplicateProject() {
		  given()
			.contentType(ContentType.JSON)
			.body(pobj)
					.when()
					.post("http://49.249.28.218:8091/addProject")
				.then()
					.assertThat().statusCode(409)
					.assertThat().time(Matchers.lessThan(3000l))
					.assertThat().contentType(ContentType.JSON)
					.log().all();
	  }
		  
	  
	  }
















	       


		
		
	
	







