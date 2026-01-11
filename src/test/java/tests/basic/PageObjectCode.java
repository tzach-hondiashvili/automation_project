package tests.basic;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pages.usual_pages.MessagesPage.MessageList;
import tests.supers.TestBase;
import util.GenUtils;


public class PageObjectCode extends TestBase {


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


	@Test
	public void test() {
		try {

			initParameters();

			WebDriver driver = app.getDriver();
			driver.get("https://www.automationexercise.com/");

			app.pages().homePage.ensurePageLoaded().clickSignupLoginLink().typeName(username).typeSignupEmail(email)
					.clickSignupBtn()
					.typePassword(password)
					.typeFirstName(firstName)
					.typeLastName(lastName)
					.typeAddress(address)
					.selectCountry(country)
					.typeState(state)
					.typeCity(city)
					.typeZip(zipcode)
					.typeMobileNumber(mobileNumber)
					.clickCreatAccountButtom()

					.varifyMessageText(MessageList.ACCOUNT_CREATED)

					.clickContinue().verifyLogoutLink().verifyDeleteLink();



			endTestSuccess();
		} catch (Throwable t) {
			onTestFailure(t);
		}
	}

	private void initParameters() {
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



