package TestNGAnnotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ExecutionOrder {

	@BeforeSuite
	public void bs() {
		System.out.println("BS");
	}
	
	@AfterSuite
	public void as() {
		System.out.println("AS");
	}
	
	@BeforeClass
	public void bc1() {
		System.out.println("BC1");
	}
	
	@AfterClass
	public void ac1() {
		System.out.println("AC1");
	}
	
//	@BeforeClass
//	public void bc2() {
//		System.out.println("BC2");
//	}
//	
//	@AfterClass
//	public void ac2() {
//		System.out.println("AC2");
//	}
	
	
	@BeforeMethod
	public void bm() {
		System.out.println("BM");
	}
	
	@AfterMethod
	public void am() {
		System.out.println("AM");
	}
	
	@Test
	public void test1() {
		System.out.println("test1");
	}
	
	@Test
	public void test2() {
		System.out.println("test2");
	}
	
	@BeforeTest
	public void btest() {
		System.out.println("Btest");
	}
	
	@AfterTest
	public void Atest() {
		System.out.println("Atest");
	}
	}
