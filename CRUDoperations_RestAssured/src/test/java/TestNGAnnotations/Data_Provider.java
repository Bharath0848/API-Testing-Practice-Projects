package TestNGAnnotations;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_Provider 
{
   
//	@DataProvider
//	public Object[][] place_data(){
//		Object[][] data=new Object[5][2];
//		data[0][0]="KanyaKumari";
//		
//		data[0][1]="Jammu"; 
//		
//		data[1][0]="TN"; 
//		data[1][1]="Assam";
//		
//		data[2][0]="IND"; 
//		data[2][1]="UAE"; 
//		
//		data[3][0]=true; 
//		data[3][1]=false; 
//		
//		data[4][0]=100; 
//		data[4][1]=0; 
//		return data;
//	}
//	
	
	// By using DataProvider Class
	
	@Test(dataProvider = "place_data",dataProviderClass = place_data_class.class)
	
	public void plan(Object o1,Object o2) {
		System.out.println("From: "+ o1+"------->"+"To:"+o2);
	 }
	
	
//@Test(dataProvider = "place_data")
//	
//	public void plan(Object o1,Object o2) {
//		System.out.println("From: "+ o1+"------->"+"To:"+o2);
//	 }
	
	
}
