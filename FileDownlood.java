package Popups;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

 
public class FileDownlood {

	public static void main(String[] args) throws InterruptedException
	{
		//set or define downlood location of the file to current project location
		String Downloadpath =System.getProperty("user.dir");
		//change the default Downlood location of the file to the current project location
		HashMap<String,Object> chromeprefs = new HashMap<String, Object>();
         chromeprefs.put("download.deafult_directory",Downloadpath);
        // perform manipulation operation on chrome browser to downlood the filr in current project location
         ChromeOptions options = new ChromeOptions();
         options.setExperimentalOption("prefs", chromeprefs);
         
         WebDriver driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://omayo.blogspot.com/p/page7.html");
        // driver.findElement(By.xpath(""));
       //  Thread.sleep(3000);
         
         //validate wheather file got downloaded in proper locations
        // File downloadedfile = new File(Downloadpath+"//DownloadDemo-master.zip");
        // if(downloadedfile.exists())
        	// System.out.println("file downloaded");
        // else
        	// System.out.println("file not downloaded");
         

		
		
		
		
	}

}
