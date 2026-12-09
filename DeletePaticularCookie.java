package webdriver;

import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeletePaticularCookie {

	public static void main(String[] args) {
        ChromeDriver driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https:/www.google.com/");
        
        Set<Cookie> allCookies = driver.manage().getCookies();
        System.out.println("size before a particular cookie delete: " +allCookies.size());
        
        driver.manage().deleteCookieNamed("AEC");
        
        Set<Cookie> allcookies = driver.manage().getCookies();
        System.out.println("size after a particular cookies delete:" +allcookies.size());
        Set<String> hs=new HashSet<String>();
        for(Cookie cookie: allcookies)
        {
        	hs.add(cookie.getName());
        }
        if(hs.contains("AEC"))
        	System.out.println("AEC cookie not delete");
        else
        	System.out.println("AEC cookie delete");
        if(!(hs.contains("AEC")))
        	System.out.println("AEC cookie deleted");    
    
	}

}
