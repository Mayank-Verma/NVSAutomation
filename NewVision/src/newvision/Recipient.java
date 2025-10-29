package newvision;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Recipient {

	private WebDriver driver;

	public Recipient(WebDriver driver) {
		this.driver = driver;
	}

	// Dashboard page Locators

	private By currencyDropdownOption = By.xpath("(//div[contains(@class,'recipient-box')])[2]");
	private By sendMoneyButton = By.id("indsendmoney");

	private By lastNameField = By.id("txtsomeoneholderlastname");
	private By phoneNumberField = By.id("txtsomeoneholderphonenumber");
	private By addressField = By.id("txtsomeoneholderaddress");
	private By stateField = By.id("txtsomeoneholderstate");
	private By cityField = By.id("txtsomeoneholdercity");
	private By postalFIeld = By.id("txtmyselfholderzipcode");
	private By dobDateField = By.id("txtsomeonedate");
	private By dobMonthDropdown = By
			.xpath("//*[@id=\"addrecipientdet\"]/div/div/div[2]/div/div[8]/div/div/div/div[2]/div");
	private By dobMonthSelection = By
			.xpath("//*[@id=\"addrecipientdet\"]/div/div/div[2]/div/div[8]/div/div/div/div[2]/div/div[1]"); // change
																											// the
																											// number to
																											// select
																											// that
																											// option
	private By dobYearField = By.id("txtsomeoneyear");
	private By recipientIdNumberField = By.id("txt262");
	private By institutionNumberField = By.id("txt257");
	private By branchTransitNumberField = By.id("txt252");
	private By branchAddressField = By.id("txt32");
	private By accountNumberFieldCAD = By.id("txt242");
	private By accountNumberFieldINR = By.id("txt37");
	private By accountNumberFieldIDR = By.id("txt97");

	private By accountNumberFieldMYR = By.id("txt87");
	private By accountNumberFieldNPR = By.id("txt22");
	private By accountNumberFieldPHP = By.id("txt62");
	private By accountNumberFieldSGD = By.id("txt52");
	private By ifscField = By.id("txt42");
	private By confirmButton = By.xpath("//*[@id=\"someoneelsemodal\"]/div/div/div[3]/a");
	private By dashboardLink = By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[1]/a");
	private By recipientLink = By.xpath("//*[@id=\"form1\"]/div[4]/main/div[1]/div/div/div/div/div[2]/div/a[4]");

	// actions

	public void goTODashboard() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// Wait for loader overlay to disappear
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ui.active.dimmer.showloader")));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(dashboardLink))).click();
	}

	public void goTORecipients() {

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// Wait for loader overlay to disappear
//		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ui.active.dimmer.showloader")));
//		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(recipientLink))).click();
		driver.findElement(By.linkText("Recipients")).click();
	}

	public void selectCurrencyAndContinue(String currency) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Step 1: Wait until dropdown is clickable and click it
		WebElement dropdown = wait
				.until(ExpectedConditions.elementToBeClickable(driver.findElement(currencyDropdownOption)));
		dropdown.click();

		// Step 2: Select target currency using JS (in case normal click fails)
		WebElement selectCurrency = driver.findElement(By.xpath("//div[contains(@data-value,'" + currency + "')]"));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectCurrency);

		// Step 3: wait for get it selected
		Thread.sleep(1500);
		// Step 4: Click Send Money after confirmation
		driver.findElement(sendMoneyButton).click();
	}

	public void amountToTransferAndContinue(String amount) throws InterruptedException {
		Thread.sleep(3000);
		WebElement transferAmountContinueButton = driver
				.findElement(By.xpath("//button[contains(@class,'sw-btn-next')]"));
		transferAmountContinueButton.click();

	}

	public void selectRecipientType(String type) throws InterruptedException {
		Thread.sleep(4000);
		WebElement element = driver
				.findElement(By.xpath("//*[@id=\"step-3\"]/div[1]/div[2]/div/div[2]/div[2]/div/a[1]"));
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
//		} catch (ElementClickInterceptedException e) {
//			System.out.println("⚠️ Normal click failed, trying JS click as fallback...");
//			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
//		}

	}

	public void enterCommonDetails(String name, String recipientCurrency) throws InterruptedException {
		Thread.sleep(1500);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement firstMiddleNameField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("txtsomeoneholdername")));
		firstMiddleNameField.sendKeys(name);
		driver.findElement(lastNameField).sendKeys(recipientCurrency);
		driver.findElement(phoneNumberField).sendKeys("9501166986");
		enterAddress();
		driver.findElement(dobDateField).sendKeys("23");
		driver.findElement(dobYearField).sendKeys("1999");

	}

	public void enterAddress() throws InterruptedException {

		WebElement input = driver.findElement(By.id("txtsomeoneholderaddress"));
		WebElement state = driver.findElement(By.id("txtsomeoneholderstate"));
		WebElement city = driver.findElement(By.id("txtsomeoneholdercity"));
		for (char i = 'a'; i <= 'z'; ++i) {
			Thread.sleep(1000);
			input.clear();
			input.sendKeys(String.valueOf(i));
			Thread.sleep(2000); // wait for suggestions to appear
			// press down arrow to navigate
			input.sendKeys(Keys.ARROW_DOWN);
			input.sendKeys(Keys.ENTER);
			Thread.sleep(1000);
			if (state.getAttribute("value").isEmpty() || city.getAttribute("value").isEmpty()) {
				continue;
			} else {
				break;
			}
		}
	}

	public void enterCADBankDetails(String AccountNo) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(recipientIdNumberField)))
				.sendKeys("12345");
		driver.findElement(institutionNumberField).sendKeys("016");
		driver.findElement(branchTransitNumberField).sendKeys("12345");
		driver.findElement(accountNumberFieldCAD).sendKeys(AccountNo);
		Select bankNameDropdown = new Select(driver.findElement(By.id("someonedrpbank")));
		bankNameDropdown.selectByVisibleText("HSBC");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(confirmButton))).click();

	}

	public void enterINRBankDetails(String AccountNo) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(ifscField))).sendKeys("SBIN0032652");
		driver.findElement(accountNumberFieldINR).sendKeys(AccountNo);
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(confirmButton))).click();

	}

	public void enterIDRBankDetails(String AccountNo) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(accountNumberFieldIDR)))
				.sendKeys(AccountNo);
		Select bankNameDropdown = new Select(driver.findElement(By.id("someonedrpbank")));
		bankNameDropdown.selectByVisibleText("ANZ");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(confirmButton))).click();
	}

	public void enterMYRBankDetails(String AccountNo) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(accountNumberFieldMYR)))
				.sendKeys(AccountNo);
		Select bankNameDropdown = new Select(driver.findElement(By.id("someonedrpbank")));
		bankNameDropdown.selectByVisibleText("AMBANK BERHAD");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(confirmButton))).click();

	}

	public void enterNPRBankDetails(String AccountNo) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(branchAddressField))).sendKeys("Nepal");
		driver.findElement(accountNumberFieldNPR).sendKeys(AccountNo);
		Select bankNameDropdown = new Select(driver.findElement(By.id("someonedrpbank")));
		bankNameDropdown.selectByVisibleText("NEPAL BANK");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(confirmButton))).click();
	}

	public void enterPHPBankDetails(String AccountNo) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(accountNumberFieldPHP)))
				.sendKeys(AccountNo);
		Select bankNameDropdown = new Select(driver.findElement(By.id("someonedrpbank")));
		bankNameDropdown.selectByVisibleText("METROBANK");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(confirmButton))).click();
	}

	public void enterSGDBankDetails(String AccountNo) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(accountNumberFieldSGD)))
				.sendKeys(AccountNo);
		Select bankNameDropdown = new Select(driver.findElement(By.id("someonedrpbank")));
		bankNameDropdown.selectByVisibleText("CITIBANK");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(confirmButton))).click();
	}

	public void deleteAllRecipients() {
		int totalRecipients = driver.findElements(By.xpath("//div[contains(@class,'bal-row')]")).size();

		for (int i = 1; i <= totalRecipients; ++i) {
			driver.findElement(By.xpath("(//div[contains(@class,'bal-row')])[1]")).click();
			driver.findElement(By.xpath("(//a[text()=' Delete recipient'])[1]")).click();
			driver.findElement(By.xpath("//div[@class='ui-dialog-buttonset']//button[text()='Delete']")).click();
			driver.findElement(By.xpath("//div[@class='ui-dialog-buttonset']//button[text()='OK']")).click();
		}
	}

	public void sendMoneyToRecipient() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
//		driver.findElement(By.xpath("(//a[@class='card_link'])[2]")).click();
//		driver.findElement(By.xpath("(//div[contains(@class,'bal-row')])[1]")).click();
//		driver.findElement(By.xpath("(//a[text()=' Send Money'])[1]")).click();


		driver.findElement(By.xpath("//a[@class='tapcube']")).click();
		Select dropdown = new Select(driver.findElement(By.id("drptransferpurpose")));
		dropdown.selectByVisibleText("Household maintenance");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue']"))).click();
		Thread.sleep(2500);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue']"))).click();
		Thread.sleep(2500);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue']"))).click();
		driver.findElement(By.xpath("//a//span[text()='Apply Coupon']")).click();
		Thread.sleep(2500);
		if (driver.findElement(By.id("divCouponsList")).getText().equalsIgnoreCase("No Coupons Available")) {
			driver.findElement(
					By.xpath("//h5[@id='staticBackdropLabel']/following-sibling::button[@class='close']//span"))
					.click();
		} else {
			driver.findElement(By.xpath("(//div[@class='coupon-box']//button[@id='applyOne'])[1]")).click();
			List<WebElement> modal = driver.findElements(By.xpath("//div[contains(@class,'modal') and contains(@class,'active')]"));

			if (modal.size() > 0) {
				System.out.println("Modal present, handling it...");
				try {
					driver.findElement(By.xpath("//button[text()='Ok']")).click();
				} catch (Exception e) {
					System.out.println("No close button on modal, skipping...");
				}
			}

		}
		Thread.sleep(3500);	
		if (driver.findElement(By.xpath("//button[.='Initiate Transaction']")).isEnabled())
			wait.until(ExpectedConditions
					.elementToBeClickable(driver.findElement(By.xpath("//button[.='Initiate Transaction']")))).click();
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		driver.findElement(By.xpath("//a[text()='I Have Made My Transaction']")).click();
		// go to Dashboard now
		driver.findElement(By.xpath("//a[text()='Dashboard']")).click();
	}

}
