package test_pomprgrm2;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base_pomprgrm2.Base;
import Pages_pomprgrm2.Login;
import Pages_pomprgrm2.Registration;


public class test extends Base{
	
@Test(priority=0)
public void test1() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Registration r=new Registration(driver);
	r.click1();
	r.click2();
	r.enter_firstname("Prajina");
	r.enter_lastname("T N");
	r.enter_email("prajina@gmail.com");
	r.enter_phone("9845673476");
	r.enter_password("12345");
	r.click3();
}
@Test(priority=1)
public void test2() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Login l=new Login(driver);
	l.click1();
	l.click2();
	l.enter_email("prajina@gmail.com");
	l.enter_password("12345");
	l.click3();
}
}
