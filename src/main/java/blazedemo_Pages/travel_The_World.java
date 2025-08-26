package blazedemo_Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class travel_The_World {
WebDriver driver;
	@FindBy(xpath="//select[@name='fromPort']")
	WebElement cityoption;
	
	@FindBy(xpath="//select[@name='toPort']")
	WebElement city;
	@FindBy(xpath="//input[@type='submit']")
	WebElement submit;
	@FindBy(xpath = "//table[@class='table']")
    WebElement flightsTable;
	public travel_The_World(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
		
		
	}
	public void selectDepartureCity() {
Select se=new Select(cityoption);	
se.selectByVisibleText("Boston");
	}
	
	public void destination() {
		
		Select se=new Select(city);
		se.selectByVisibleText("London");
	
	}
	public void clickOnFindFlight() {
		submit.click();
	}
	public void print_AllPrice() {
	int row=driver.findElements(By.xpath("//table[@class='table']//tr")).size();
	int col=driver.findElements(By.xpath("//table[@class='table']//tr[2]//td")).size();

	for(int i=1;i<=row;i++) {
        List<WebElement> cols = driver.findElements(By.xpath("//table[@class='table']//tbody//tr[" + i + "]//td"));

	for(int j=1;j<=cols.size();j++) {
	String li=driver.findElement(By.xpath("//table[@class='table']//tr["+ i + "]//td["+ j + "]")).getText();
	System.out.print(li+" | ");
	}
	System.out.println();
	}
	}
	public void print_AllPrice2() {
	    // ✅ wait until the table is visible
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@class='table']//tbody")));

	    // ✅ get all rows inside tbody
	    List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr"));

	    for (int i = 1; i <= rows.size(); i++) {
	        // get all cells in current row
	        List<WebElement> cols = driver.findElements(By.xpath("//table[@class='table']//tbody//tr[" + i + "]//td"));

	        for (int j = 1; j <= cols.size(); j++) {
	            String li = driver.findElement(
	                By.xpath("//table[@class='table']//tbody//tr[" + i + "]//td[" + j + "]")
	            ).getText();
	            System.out.print(li + " | ");
	        }
	        System.out.println();
	    }}
	public void selectMinPriceFlight() {
        List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr"));

        double minPrice = Double.MAX_VALUE;
        WebElement minPriceButton = null;

        for (WebElement row : rows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            String priceText = cols.get(cols.size() - 1).getText();
            double price = Double.parseDouble(priceText.replace("$", "").trim());

            WebElement button = cols.get(0).findElement(By.tagName("input"));

            if (price < minPrice) {
                minPrice = price;
                minPriceButton = button;
            }
        }

        if (minPriceButton != null) {
            minPriceButton.click();
            System.out.println("Clicked flight with min price: $" + minPrice);
        }
    }

public void selectMinAndMaxPriceFlights() {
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

        // Check min
        if (price < minPrice) {
            minPrice = price;
            minPriceButton = button;
        }

        // Check max
        if (price > maxPrice) {
            maxPrice = price;
            maxPriceButton = button;
        }
    }

    // ✅ Click both if needed
    if (minPriceButton != null) {
        minPriceButton.click();
        System.out.println("Clicked flight with MIN price: $" + minPrice);
    }

    if (maxPriceButton != null) {
        maxPriceButton.click();
        System.out.println("Clicked flight with MAX price: $" + maxPrice);
    }
}

public void selectMinAndMaxPriceFlights2() {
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

        // Check min
        if (price < minPrice) {
            minPrice = price;
            minPriceButton = button;
        }

        // Check max
        if (price > maxPrice) {
            maxPrice = price;
            maxPriceButton = button;
        }
    }

    // ✅ Click both if needed
    if (minPriceButton != null) {
        minPriceButton.click();
        System.out.println("Clicked flight with MIN price: $" + minPrice);
    }

   /* if (maxPriceButton != null) {
        maxPriceButton.click();
        System.out.println("Clicked flight with MAX price: $" + maxPrice);
    }*/
}
}

  /*  WebDriver driver;

    // Departure dropdown
    @FindBy(xpath = "//select[@name='fromPort']")
    private WebElement departureDropdown;

    // Destination dropdown
    @FindBy(xpath = "//select[@name='toPort']")
    private WebElement destinationDropdown;

    // Submit button
    @FindBy(xpath = "//input[@type='submit']")
    private WebElement findFlightsBtn;

    // Constructor
    public home_Page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Select departure city
    public void selectDepartureCity(String city) {
        Select select = new Select(departureDropdown);
        select.selectByVisibleText(city);
    }

    // Select destination city
    public void selectDestinationCity(String city) {
        Select select = new Select(destinationDropdown);
        select.selectByVisibleText(city);
    }

    // Click Find Flights button
    public void clickFindFlights() {
        findFlightsBtn.click();
    }
}
*/
