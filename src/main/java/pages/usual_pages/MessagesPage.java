package pages.usual_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import pages._pages_mngt.MainPageManager;
import pages.super_pages.MenusPage;

public class MessagesPage extends MenusPage {

    public enum MessageList{
        ACCOUNT_CREATED {
            public String toString() {
                return "ACCOUNT CREATED!";
            }
        },
        ACCOUNT_DELETED {
            public String toString() {
                return "ACCOUNT DELETED!";
            }
        }
    }

    public MessagesPage(MainPageManager pages) {
        super(pages);
    }

    public MessagesPage ensurePageLoaded() {
        super.ensurePageLoaded();
        waitBig.until(ExpectedConditions.visibilityOf(driver.findElement(By.linkText("Continue"))));
        return this;
    }

    public MessagesPage varifyMessageText(MessageList expectedMessage) {
        log.info("Check in the message page that an account was created...");
        String actualTextRegistration = driver.findElement(By.cssSelector(".title>b")).getText();
        Assert.assertEquals(expectedMessage.toString(), actualTextRegistration, "Expected value: '" + expectedMessage + "', but actually is '" +
                actualTextRegistration + "'");
        return this;
    }

    public HomePage clickContinue(){
        log.info("Click 'Continue'");
        driver.findElement(By.cssSelector("a[data-qa='continue-button']")).click();
        return pages.homePage.ensurePageLoaded();
    }




}
