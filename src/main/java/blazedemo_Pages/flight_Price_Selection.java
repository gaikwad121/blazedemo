package blazedemo_Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class flight_Price_Selection {

	WebDriver driver;
	
	@FindBy(xpath="")
	WebElement price;
	public flight_Price_Selection(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String selectMinOrMaxPriceFlight(String userChoice) {
	    List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr"));

	    double minPrice = Double.MAX_VALUE;
	    double maxPrice = Double.MIN_VALUE;
	    WebElement minPriceButton = null;
	    WebElement maxPriceButton = null;

	    for (WebElement row : rows) {
	        List<WebElement> cols = row.findElements(By.tagName("td"));

	        // Assume last column is price
	        String priceText = cols.get(cols.size() - 1).getText();
	        double price = Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));

	        // Assume first column has <input> button
	        WebElement button = cols.get(0).findElement(By.tagName("input"));

	        // Track min
	        if (price < minPrice) {
	            minPrice = price;
	            minPriceButton = button;
	        }

	        // Track max
	        if (price > maxPrice) {
	            maxPrice = price;
	            maxPriceButton = button;
	        }
	    }

	    // ✅ Handle based on user choice
	    if ("min".equalsIgnoreCase(userChoice) && minPriceButton != null) {
	        minPriceButton.click();
	        System.out.println("Clicked flight with MIN price: $" + minPrice);
	    } else if ("max".equalsIgnoreCase(userChoice) && maxPriceButton != null) {
	        maxPriceButton.click();
	        System.out.println("Clicked flight with MAX price: $" + maxPrice);
	    } else {
	        System.out.println("❌ Invalid choice: " + userChoice);
	    }
		return userChoice;
	}

public void min() {
	driver.findElement(By.id("inputName")).sendKeys("hello");
	driver.findElement(By.id("address")).sendKeys("Sr , Maharashtra");
	driver.findElement(By.id("city")).sendKeys("Sr");
	driver.findElement(By.id("state")).sendKeys("MaH");
	driver.findElement(By.id("zipCode")).sendKeys("hello");
	driver.findElement(By.id("address")).sendKeys("Sr , Maharashtra");
	driver.findElement(By.id("city")).sendKeys("Sr");
	driver.findElement(By.id("state")).sendKeys("MaH");
	WebElement s=driver.findElement(By.id("cardType"));
	Select se=new Select(s);
	se.selectByIndex(1);
	driver.findElement(By.id("creditCardNumber")).sendKeys("1234");
	driver.findElement(By.id("creditCardYear")).sendKeys("2010");
	driver.findElement(By.id("nameOnCard")).sendKeys("simith");
	driver.findElement(By.xpath("//input[@value=\"Purchase Flight\"]")).click();
String actual_Title ="BlazeDemo Confirmation";
String expected_Title=driver.getTitle();
if(actual_Title.equals(expected_Title)) {
	System.out.println("The flight is booked ! Thank you !");
}else {
	System.out.println("Sorry your booking not done ");
}

}
public void max() {
	driver.findElement(By.id("inputName")).sendKeys("hello");
	driver.findElement(By.id("address")).sendKeys("Sr , Maharashtra");
	driver.findElement(By.id("city")).sendKeys("Sr");
	driver.findElement(By.id("state")).sendKeys("MaH");
	driver.findElement(By.id("zipCode")).sendKeys("hello");
	driver.findElement(By.id("address")).sendKeys("Sr , Maharashtra");
	driver.findElement(By.id("city")).sendKeys("Sr");
	driver.findElement(By.id("state")).sendKeys("MaH");
	WebElement s=driver.findElement(By.id("cardType"));
	Select se=new Select(s);
	se.selectByIndex(1);
	driver.findElement(By.id("creditCardNumber")).sendKeys("1234");
	driver.findElement(By.id("creditCardYear")).sendKeys("2010");
	driver.findElement(By.id("nameOnCard")).sendKeys("simith");
	driver.findElement(By.xpath("//input[@value=\"Purchase Flight\"]")).click();
String actual_Title ="BlazeDemo Confirmation";
String expected_Title=driver.getTitle();
if(actual_Title.equals(expected_Title)) {
	System.out.println("The flight is booked ! Thank you !");
}else {
	System.out.println("Sorry your booking not done ");
}

}


}















