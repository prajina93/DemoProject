package Base_pomprgrm2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class Base {
public WebDriver driver;
String url="https://ecommerce-playground.lambdatest.io/index.php?route=common/home";

@BeforeTest
public void setup() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
}
//@BeforeMethod
@BeforeTest
public void url() {
	driver.get(url);
}
}
