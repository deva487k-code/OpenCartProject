package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Search_iphonelink extends BasePage {

	public Search_iphonelink(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//button[@id='button-cart']")
	WebElement clkaddtocart;

	@FindBy(xpath = "//div[contains(@class,'alert-success')]")
	WebElement confMsg;

	public void ClickAddToCart() {
		clkaddtocart.click();
	}

	public String CartConfiMsg() {
		confMsg.getText();

		try {
			return (confMsg.getText());
		} catch (Exception e) {
			return (e.getMessage());
		}
	}

}
