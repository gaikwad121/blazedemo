package blazedemo_Test;

import org.testng.annotations.Test;

import base.BaseTest;
import blazedemo_Pages.flight_Price_Selection;
import blazedemo_Pages.travel_The_World;
// blazedemo flightselection according user choice
public class test_blazedemo extends BaseTest {
	String min=null;
    String max=null;
	@Test
	void test1() {
		travel_The_World home = new travel_The_World(driver);
       home.selectDepartureCity();
       home.destination();
       home.clickOnFindFlight();
       flight_Price_Selection se=new flight_Price_Selection(driver);
       String choice=se.selectMinOrMaxPriceFlight("max");

       
    if(choice.equals(min)) {
    	se.min();
    }else {
    	se.max();
    }
      // home.selectMinAndMaxPriceFlights2();

//home.print_AllPrice();
//home.selectMinPriceFlight();
       //String priceAccordingUserchoice="";
       
    //home.selectMinAndMaxPriceFlights();
	}
}
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
//home.print_AllPrice2();
        // Select Departure = Boston
       // home.selectDepartureCity("Boston");

        // Select Destination = London
       // home.selectDestinationCity("London");

        // Click Find Flights
        //home.clickFindFlights();

        // ✅ Check page title (Reserve Page)
    //    System.out.println("Page Title after clicking: " + driver.getTitle());

       // driver.quit();
    