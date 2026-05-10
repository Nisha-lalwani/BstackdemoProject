package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class LoginPage {

    private WebDriver driver;

    private By signInButton   = By.id("signin");
    private By loginButton    = By.id("login-btn");
    private By profileName    = By.cssSelector(".username");
    private By errorMessage   = By.cssSelector(".api-error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSignIn() {
        driver.findElement(signInButton).click();
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isLoginSuccessful() {
        return driver.findElements(profileName).size() > 0;
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    // --- Dropdown flow (valid login) ---
    public void selectUsername(String username) {
        driver.findElement(By.id("username")).click();
        driver.findElement(By.xpath("//div[@id='username']//div[text()='" + username + "']")).click();
    }

    public void selectPassword(String password) {
        driver.findElement(By.id("password")).click();
        driver.findElement(By.xpath("//div[@id='password']//div[text()='" + password + "']")).click();
    }

    public void enterAndCreateUsername(String username) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click dropdown container first
        WebElement dropdown = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("username"))
        );

        dropdown.click();

        // Now React input becomes active
        WebElement input = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[id*='react-select']")
            )
        );

        input.sendKeys(username);

        // Select create option
        WebElement createOption = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(text(),'Create \"" + username + "\"')]")
            )
        );

        createOption.click();
    }
    
    public void enterAndCreatePassword(String password) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement passwordDropdown = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("password"))
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", passwordDropdown);

        passwordDropdown.click();

        WebElement passwordInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#password input")
            )
        );

        passwordInput.sendKeys(password);

        WebElement createOption = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(text(),'Create \"" + password + "\"')]")
            )
        );

        createOption.click();
    }
    
    private By errorMessage1 =
    	    By.xpath("//*[contains(text(),'Invalid')]");

    	public String getErrorMessage1() {

    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	    return wait.until(
    	        ExpectedConditions.visibilityOfElementLocated(errorMessage1)
    	    ).getText().trim();
    	}
}
   
    	
