package Pages_pomprgrm2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registration {
public WebDriver driver;

@FindBy(xpath = "//li[@class='nav-item dropdown dropdown-hoverable'][2]") WebElement myaccount;
@FindBy(xpath = "//a[contains(@href,'register')]") WebElement register;
@FindBy(xpath = "//input[@name='firstname']") WebElement firstname;
@FindBy(xpath = "//input[@name='lastname']") WebElement lastname;
@FindBy(xpath = "//input[@name='email']") WebElement email;
@FindBy(xpath = "//input[@name='telephone']") WebElement phone;
@FindBy(xpath = "//input[@name='password']") WebElement password;
@FindBy(xpath = "//input[@name='confirm']") WebElement confirm;
@FindBy(xpath = "//label[@for='input-newsletter-no']") WebElement subscribe;
@FindBy(xpath = "//label[@for='input-agree']") WebElement agree;
@FindBy(xpath = "//input[@value='Continue']")WebElement continueBtn;

public Registration(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
public void click1() {
	Actions act=new Actions(driver);
	act.moveToElement(myaccount);
	act.build().perform();
}
public void click2() {
	register.click();
}

public void enter_firstname(String first) {
	firstname.sendKeys(first);
}
public void enter_lastname(String last) {
	lastname.sendKeys(last);
}
public void enter_email(String Email) {
	email.sendKeys(Email);
}
public void enter_phone(String no) {
	phone.sendKeys(no);
}
public void enter_password(String pass) {
	password.sendKeys(pass);
}
public void click3() {
	confirm.click();
}
}
