package TestNGAnnotations;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo {
@Test(priority = 2,invocationCount = 2)
public void testA() {
	
	System.out.println("testA");
	Assert.fail();
	
}

@Test(priority = 1,dependsOnMethods = "testA")
public void testB() {
	System.out.println("testB");
}

@Test(priority = 3)
public void testC() {
	System.out.println("testC");
}
}
