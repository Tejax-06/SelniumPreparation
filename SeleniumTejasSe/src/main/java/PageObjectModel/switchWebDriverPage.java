package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class switchWebDriverPage {

	
	 WebDriver driver;

	    public switchWebDriverPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	@FindBy(xpath="//a[text()='Click Here']")
		private WebElement link;



	public WebElement getLink() {
		return link;
	}

	@FindBy(xpath="//a")
	private WebElement links;

	public WebElement getLinks() {
		return links;
	}
	
	

	
	
}
