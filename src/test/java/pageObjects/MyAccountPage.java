package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//h2[text()='My Account']") // MyAccount Page heading
	WebElement msgHeading;

	@FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']") // added in step6
	WebElement lnkLogout;

	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement searchbox;
	@FindBy(xpath = "//button[@class='btn btn-default btn-lg']")
	WebElement searchclk;

	public boolean isMyAccountPageExists() {
		try {
			return (msgHeading.isDisplayed());
		} catch (Exception e) {
			return false;
		}
	}

	public void clickLogout() {
		lnkLogout.click();
	}

	public void searchtxt(String search) {
		searchbox.sendKeys(search);
	}

	public void searchBTNClick() {
		searchclk.click();
	}

}