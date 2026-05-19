package final2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultTest {
	@Test
	public void testLogin() {
		Assert.assertEquals(Result.validate("admin", "admin123"),"Login successfull");
	}
	
	@Test
	public void testNullusername() {
		Assert.assertEquals(Result.validate(null, "ajd"),"invalid login");
	}
	
	@Test
	public void testNullpassword() {
		Assert.assertEquals(Result.validate("sgg",null),"invalid login");
	}
	
	@Test
	public void testInvalidUsername() {
		Assert.assertEquals(Result.validate("agv","admin123"),"login failed");
	}
	
	@Test
	public void testInvalidPassword() {
		Assert.assertEquals(Result.validate("admin","admin14"),"login failed");
	}
	
	

}
