package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchedPage extends BasePage {

	public SearchedPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//div[@class='caption']//a[contains(text(),'iPhone')]")
	WebElement iphonelnk;

	@FindBy(xpath = "//div[@class='product-thumb']//h4/a")
	WebElement productnameiphone;

	@FindBy(xpath = "//div[@class='product-layout product-grid col-lg-3 col-md-3 col-sm-6 col-xs-12']//button[1]")
	WebElement laptopdel;

	public void iphonelnkClick() {
		iphonelnk.click();
	}

	public String productname1() {
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(productnameiphone));
		return productnameiphone.getText();
	}

	public void clickLaptop() {
		laptopdel.click();
	}

}
