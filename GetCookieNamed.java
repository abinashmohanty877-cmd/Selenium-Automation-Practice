package webdriver;
import org.openqa.selenium.Cookie;
import java.util.HashSet;
import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetCookieNamed {

	public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https:/www.google.com/");
        
        
        Set<Cookie> allCookies =driver.manage().getCookies();
        Set<String> set = new HashSet<String>();
        for(Cookie c : allCookies)
        {
        	set.add (c.getName());
        	
        }
        if(set.contains("AEC"))
        	System.out.println("AEC cookies is present");
        
        System.out.println("_________");
         
        
        Cookie cookie = driver.manage().getCookieNamed("AEC");
        if(cookie.getName().equals("AEC"))
        System.out.println("AEC cookie is present");
	}

}
