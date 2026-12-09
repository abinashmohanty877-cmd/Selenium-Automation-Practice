package webdriver;

import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.Cookie;

public class DeleteAllCookie {

	public static void main(String[] args) {
     ChromeDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https:/www.google.com/");
     
     Set<Cookie> allCookies = driver.manage().getCookies();
     System.out.println("size before all delete:" + allCookies.size());
     
     driver.manage().deleteAllCookies();
     
     Set<Cookie> allCookie = driver.manage().getCookies();
     System.out.println("size after all delete:" + allCookie.size());
     
     if(allCookies.size() ==0)
    	 System.out.println("all cookies are delete");
    	 
     
     
	}

}
