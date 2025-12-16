package com.ninza.hrm.apiProjectTest;

import static io.restassured.RestAssured.given;

import java.sql.ResultSet;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.api.PojoClasses.ProjectPojo;
import com.ninza.hrm.api.genericUtility.DatabaseUtility;
import com.ninza.hrm.api.genericUtility.FileUtility;
import com.ninza.hrm.api.genericUtility.JavaUtility;
import com.ninza.hrm.contants.endpoints.IEndPoint;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProjectTestWithUtrility {
	JavaUtility jlib= new JavaUtility();
	FileUtility flib= new FileUtility();
	DatabaseUtility dblib= new DatabaseUtility();
	
	ProjectPojo pobj;

	@Test

	public void addSingleProjectWithCreated() {
		//crete an object to pojo
			
			String BASEURI = flib.getDataFromPropertyFile("BASEUri");
			   String expmsg="Successfully Added";
			   String ProjectName="KIWI-nx"+jlib.getRandomeNumber();
			   
			 pobj= new ProjectPojo(ProjectName,"created","afshan","0");
			
			
		Response	resp =given()
			.contentType(ContentType.JSON)
			.body(pobj)
					.when()
					.post(BASEURI+IEndPoint.ADD_PROJ);
					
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
		       
		       //use utility for database access
		      ResultSet res = dblib.executeSelectQuery("select *from project");
		    // boolean flag = dblib.executeNonSelectQuery("");
		     // assert.assertTrue(flag,"project in DB is not verified ") 
		      
		      
		      
		      
	}
		  @Test(dependsOnMethods="createSingleProject")
		  public void createduplicateProject() {
			  String BASEURI = flib.getDataFromPropertyFile("BASEUri");
			  given()
				.contentType(ContentType.JSON)
				.body(pobj)
						.when()
						.post(BASEURI+IEndPoint.ADD_PROJ)
					.then()
						.assertThat().statusCode(409)
						.assertThat().time(Matchers.lessThan(3000l))
						.assertThat().contentType(ContentType.JSON)
						.log().all();
				
			  
		  
		  }
}
