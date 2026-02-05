package Pages_pomprgrm2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
public WebDriver driver;
@FindBy(xpath = "//li[@class='nav-item dropdown dropdown-hoverable'][2]") WebElement myaccount;
@FindBy(xpath = "//a[contains(@href,'login')]") WebElement login;
@FindBy(xpath = "//input[@name='email']") WebElement email;
@FindBy(xpath = "//input[@name='password']") WebElement password;
@FindBy(xpath = "//input[@type='submit']") WebElement loginBtn;

public Login(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void click1() {
	Actions act=new Actions(driver);
	act.moveToElement(myaccount);
	act.build().perform();
}
public void click2() {
	login.click();
}
public void enter_email(String name) {
	email.sendKeys(name);
}
public void enter_password(String pass) {
	password.sendKeys(pass);
}
public void click3() {
	loginBtn.click();
}
}
