package webdriver;

import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddACookie {

	public static void main(String[] args) {
        ChromeDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https:/www.google.com/");
        
        Set<Cookie> allCookies = driver.manage().getCookies();
        System.out.println("size before a particular cookie added: " +allCookies.size());
        
        Cookie c = new Cookie("abhi","abhi123");
        driver.manage().addCookie(c);
        
        Set<Cookie> allcookies = driver.manage().getCookies();
        System.out.println("size after a particular cookies added:" +allcookies.size());
        Set<String> hs=new HashSet<String>();
        for(Cookie cookie: allcookies)
        {
        	hs.add(cookie.getName());
        }
        if(hs.contains("abhi"))
        	System.out.println("abhi cookie added");
       
	}

}
