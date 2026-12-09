package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitle {

	public static void main(String[] args) {
		
           ChromeDriver driver=new ChromeDriver();
           driver.get("https://www.google.com/"); 
           System.out.println(driver.getTitle());
           
           if(driver.getTitle().equals("Google"))
           if(driver.getTitle().equalsIgnoreCase("Google"))
           if(driver.getTitle().contains("Goo"))
        	   
           if(driver.getTitle().contentEquals("Google"))
        	   System.out.println("title validated");
           else
        	   System.out.println("title not validated");
	
	}
	

}
