import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchItemInAmzon {
	
	public static int Generatenumber() {
	
	 Random random = new Random();

     int number = 10000000 + random.nextInt(90000000);

     System.out.println("Random 10-digit Number: " + number);
     return number;
 }

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://www.amazon.com/");
        Thread.sleep(3000);
        WebElement Searchitem= driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));
        Searchitem.click();
       long number = Generatenumber();
        
        Searchitem.sendKeys("Mobile"+number);
        
        
        
	}

}
