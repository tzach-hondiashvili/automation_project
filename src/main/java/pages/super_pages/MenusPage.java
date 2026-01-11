package pages.super_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import pages._pages_mngt.MainPageManager;
import pages.usual_pages.LoginOrSignupPage;
import pages.usual_pages.MessagesPage;




public class MenusPage extends AnyPage{

	public MenusPage(MainPageManager pages) {
		super(pages);
	}

	public MenusPage ensurePageLoaded() {
		super.ensurePageLoaded();
		waitBig.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("body")));
		return this;
	}

	public LoginOrSignupPage clickSignupLoginLink()
	{
		log.info("Click on the link 'Signup/Login' ");
		driver.findElement(By.linkText("Signup / Login")).click();
		return pages.loginOrSignupPage.ensurePageLoaded();
	}

	public MenusPage verifyLogoutLink(){
		log.info("Verify Home screen open with option to Logout");
		driver.findElement(By.linkText("Logout"));
		return this;
	}

	public MenusPage verifyDeleteLink(){
		log.info("Verify Home screen open with option to Delete");
		driver.findElement(By.linkText("Delete Account"));
		return this;
	}
}
