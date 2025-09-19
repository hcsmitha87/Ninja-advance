package testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {
	@Test(dataProvider="logindetails")
	public void login(String username, String password) {
		System.out.println(username+"===="+password);
	}
@DataProvider
public Object[][]logindetails(){
	Object [][] objrr=new Object[3][2];
	objrr[0][0]="amrutha";
	objrr[0][1]="amrutha123";
	
	objrr[1][0]="harisha";
	objrr[1][1]="harisha123";
	
	objrr[2][0]="basamma";
	objrr[2][1]="b123";
	
	return objrr;
}
}
