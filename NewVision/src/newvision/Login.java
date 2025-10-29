package newvision;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login {

    private WebDriver driver;

    // Replace with real locators
    private By emailField  	     = By.id("txtLoginId");
    private By passwordField	 = By.id("txtPassword");
    private By loginButton   	 = By.xpath("//*[@id=\"form1\"]/section/div/div/div/div[2]/div[2]/div/div/a");
    private By OTPField		     = By.id("txtotp");
    private By OTPVerifyButton   = By.xpath("//*[@id=\"otpmodal\"]/div/div/div[3]/a");

    public Login(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://demonewvisionservices.webcomsystems.net.au/Login");
    }
   

 // actions
    public void enterEmail(String email) {
    	  driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
    	driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
    
    public void enterOTP(String otp) {
    	driver.findElement(OTPField).sendKeys(otp);
    }
    
    public void verifyOTP() {
    	driver.findElement(OTPVerifyButton).click();
    }
    
}
