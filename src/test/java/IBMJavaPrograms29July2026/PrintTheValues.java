package IBMJavaPrograms29July2026;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintTheValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
        driver.findElements(By.xpath("//tbody//tr//td[3][not(.<//tbody//tr//td[3])]"));
	}

}
