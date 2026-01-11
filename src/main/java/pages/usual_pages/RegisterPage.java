package pages.usual_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.Select;
import pages._pages_mngt.MainPageManager;
import pages.super_pages.MenusPage;


public class RegisterPage extends MenusPage{

	public RegisterPage(MainPageManager pages) {
		super(pages);
	}

	public RegisterPage ensurePageLoaded() {
		super.ensurePageLoaded();
		log.info("Verify that register page opened successfully");
		waitBig.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("button[data-qa='create-account']"))));
		return this;
	}

	public RegisterPage typePassword(String password) {
		log.info("Fill password " + password + "'");
		driver.findElement(By.id("password")).sendKeys(password);
		return this;
	}

	public RegisterPage typeFirstName(String firstName) {
		log.info("Fill first name with " + firstName + "'");
		driver.findElement(By.name("first_name")).sendKeys(firstName);
		return this;
	}

	public RegisterPage typeLastName(String lastName) {
		log.info("Fill last name with " + lastName + "'");
		driver.findElement(By.name("last_name")).sendKeys(lastName);
		return this;
	}

	public RegisterPage typeAddress(String address) {
		log.info("Fill address with " + address + "'");
		driver.findElement(By.id("address1")).sendKeys(address);
		return this;
	}

	public RegisterPage selectCountry(String country) {
		log.info(" Choose a country " + country);
		Select countryDropdown = new Select(driver.findElement(By.id("country")));
		countryDropdown.selectByVisibleText(country);
		return this;
	}

	public RegisterPage typeState(String state) {
		log.info("Fill state " + state + "'");
		driver.findElement(By.id("state")).sendKeys(state);
		return this;
	}
	public RegisterPage typeCity(String city) {
		log.info("Fill city " + city + "'");
		driver.findElement(By.id("city")).sendKeys(city);
		return this;
	}
	public RegisterPage typeZip(String zipcode) {
		log.info("Fill zip code " + zipcode + "'");
		driver.findElement(By.id("zipcode")).sendKeys(zipcode);
		return this;

	}

	public RegisterPage typeMobileNumber(String mobileNumber) {
		log.info("Fill mobile number " + mobileNumber + "'");
		driver.findElement(By.id("mobile_number")).sendKeys(mobileNumber);
		return this;
	}

	public MessagesPage clickCreatAccountButtom() {
		log.info("Click \"create account\"");
		driver.findElement(By.cssSelector("button[data-qa='create-account']")).submit();
		return pages.messagesPage.ensurePageLoaded();
	}


}