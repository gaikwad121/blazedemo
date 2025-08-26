package blazedemo_Pages;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class home_Page {
WebDriver driver;
@FindBy(linkText="home")
WebElement home_Btn;

@FindBy(xpath="//input[@id=\"email\"]")
WebElement userName;
@FindBy(xpath="//input[@id=\"password\"]")
WebElement password;
@FindBy(linkText ="Login")
WebElement loginBtn;
@FindBy(linkText="Forgot Your Password?")
WebElement forgot_Pass;
@FindBy(id="email")
WebElement email_id;
@FindBy(xpath="//button[@type=\"submit\"]")
WebElement restPass;
public home_Page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

public void homeBtn() {
	home_Btn.click();
}
public void credentials() {
	userName.sendKeys("hello@gmail.com");
	password.sendKeys("1234");
}
public void login() {
	loginBtn.click();
	System.out.println("clicked on login button");
}
public void forpass() {
	forgot_Pass.click();	
}
public void emailId() {
	email_id.sendKeys("jy@gmail.com");
}
public void restpass() {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(restPass));
	restPass.click();
}
}








