package tests.basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import tests.supers.TestBase;
import util.GenUtils;

import org.testng.Assert;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;

public class OldCodeTest extends TestBase {

	final static String ACCOUNT_CREATED = "ACCOUNT CREATED!";
	final static String ACCOUNT_DELETED = "ACCOUNT DELETED!";
	private String username;
	private String email;
	private String password;
	private String firstName;
	private String lastName;
	private String address;
	private String state;
	private String country;
	private String city;
	private String zipcode;
	private String mobileNumber;
	private final static String SITE_NAME = "https://www.automationexercise.com/";

	@Test
	public void test() {
		try {

			initParameter();

			WebDriver driver = app.getDriver();

			log.info("Opening site '"+ SITE_NAME +"'...");
			driver.get(SITE_NAME);

			log.info("Verify that main page opened successfully");
			driver.findElement(By.className("features_items"));

			log.info("Click 'Signup / Login' Link");
			driver.findElement(By.linkText("Signup / Login")).click();

			log.info("Verify that page 'Signup/Login' opened successfully");
			driver.findElement(By.className("signup-form"));

			log.info("Under New User Signup! Fill Name " + "with " + username + "'");
			driver.findElement(By.name("name")).sendKeys(username);

			log.info("Under New User Signup! Fill email " + "with " + email + "'");
			driver.findElement(By.cssSelector("[data-qa='signup-email']")).sendKeys(email);

			log.info("Click \"signup");
			driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();

			log.info("Verify that register page opened successfully");
			driver.findElement(By.cssSelector("button[data-qa='create-account']"));

			log.info("Fill password " + password + "'");
			driver.findElement(By.id("password")).sendKeys(password);

			log.info("Fill first name with " + firstName + "'");
			driver.findElement(By.name("first_name")).sendKeys(firstName);

			log.info("Fill last name with " + lastName + "'");
			driver.findElement(By.name("last_name")).sendKeys(lastName);

			log.info("Fill address with " + address + "'");
			driver.findElement(By.id("address1")).sendKeys(address);

			log.info(" Choose a country " + country);
			Select countryDropdown = new Select(driver.findElement(By.id("country")));
			countryDropdown.selectByVisibleText(country);

			log.info("Fill state " + state + "'");
			driver.findElement(By.id("state")).sendKeys(state);

			log.info("Fill city " + city + "'");
			driver.findElement(By.id("city")).sendKeys(city);

			log.info("Fill zip code " + zipcode + "'");
			driver.findElement(By.id("zipcode")).sendKeys(zipcode);

			log.info("Fill mobile number " + mobileNumber + "'");
			driver.findElement(By.id("mobile_number")).sendKeys(mobileNumber);

			log.info("Click \"create account\"");
			driver.findElement(By.cssSelector("button[data-qa='create-account']")).submit();

			log.info("Check in the message page that an account was created...");
			String actualTextRegistration = driver.findElement(By.cssSelector(".title>b")).getText();
			Assert.assertEquals(actualTextRegistration, ACCOUNT_CREATED,
					"Expected value: '" + ACCOUNT_CREATED + "'");

			log.info("Click 'Continue'");
			driver.findElement(By.cssSelector("a[data-qa='continue-button']")).click();


			GenUtils.sleepMillis(1000);



			endTestSuccess();
		} catch (Throwable t) {
			onTestFailure(t);
		}
	}

	private void initParameter() {
		String timestamp = GenUtils.getCurrentTimestamp(GenUtils.TIME_FORMAT_ddMMyyHHmmSSS);

		username = "Moshe Biton";
		email = "MosheBiton" + timestamp + "@gmail.com";
		password = "123456";
		firstName = "Moshe";
		lastName = "Biton";
		address = "910 W Parker Rd";
		state = "NY";
		country = "United States";
		city = "Buffalo";
		zipcode = "10001";
		mobileNumber = "054-123-1234";
	}
}
