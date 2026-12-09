package webdriver;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCookie {

	public static void main(String[] args) {
         ChromeDriver driver=new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://www.google.com/");
         Set<Cookie> allCookies = driver.manage().getCookies();
         System.out.println(allCookies.size());
         
         for (Cookie c : allCookies)
         {
        	 System.out.println(c.getName());
        	 System.out.println(c.getValue());
        	 System.out.println(c.getDomain());
        	 System.out.println(c.getPath());
        	 System.out.println(c.getExpiry());
        	 System.out.println("=============");


        	 System.out.println("+++++++++++++++++");
        	 Iterator<Cookie> it=allCookies.iterator();
        	 
        	 while(it.hasNext())
        	 {
        		 System.out.println(it.next().getName());
        	 }
         }  
	}

}
