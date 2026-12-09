package webdriver;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidateCookies {

	public static void main(String[] args) {
       ChromeDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("gttps://www.google.com/");
       
       List<String> al =new ArrayList<String>();
       al.add("NID");
       al.add("AEC");
       al.add("SEARCH_SAMESITE");
       al.add("__Secure-Strp");
       
       //actual result
       Set<Cookie> allCookies = driver.manage().getCookies();
       Set<String> set=new HashSet<String>();
       for(Cookie c : allCookies)
       {
    	   set.add(c.getName());
       }
       System.out.println(set);
       
       if(set.containsAll(al))
         System.out.println("all cookies present");
       else
         System.out.println("all cookies not presents");

       
	}

}
