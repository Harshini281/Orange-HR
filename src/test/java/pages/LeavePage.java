package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePage extends BasePage {

    public LeavePage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='Leave']")
    WebElement leaveMenu;

    @FindBy(xpath = "//a[text()='Apply']")
    WebElement applyLeave;

    @FindBy(xpath = "(//div[contains(@class,'oxd-select-text')])[1]")
    WebElement leaveType;

    @FindBy(xpath = "//textarea")
    WebElement commentBox;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement applyButton;

    public void applyLeave(String comment) {

        leaveMenu.click();

        applyLeave.click();

        leaveType.click();

        commentBox.sendKeys(comment);

        applyButton.click();
    }
}