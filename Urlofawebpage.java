package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Urlofawebpage {

       public class GetcurrentUrl
       {
    	   public static void main(String[] args)
    	   {
    		   ChromeDriver driver=new ChromeDriver();
    		   driver.get("https//www.myntra.com/");
    		   System.out.println(driver.getCurrentUrl());
       }
	}

}
