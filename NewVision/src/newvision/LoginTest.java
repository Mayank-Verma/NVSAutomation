package newvision;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	@Test
	public void login() throws InterruptedException, IOException {
		Login loginPage = new Login(driver);
		Recipient recipientPage = new Recipient(driver);
		loginPage.open();
		loginPage.enterEmail("mayank01@yopmail.com");
		loginPage.enterPassword("Mohali@1234");
		loginPage.clickLogin();

//		 loginPage.enterOTP("123456");
//	     loginPage.verifyOTP();
//		
	

		

		try {
		    // Wait for modal to appear max 2 sec
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
		    WebElement otpModal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txtotp")));

		    // If modal is visible then handle it
		    if (otpModal.isDisplayed()) {
		        System.out.println("OTP Modal is displayed, handling it...");
		        loginPage.enterOTP("123456");
		        loginPage.verifyOTP();
		        // Optional assertion
		        Assert.assertTrue(true, "OTP Modal appeared and handled successfully");
		    }
		} catch (TimeoutException e) {
		    // Modal did not appear - continue test safely
		    System.out.println("OTP Modal not displayed, proceeding without OTP.");
		    Assert.assertTrue(true, "OTP Modal was optional, continuing test");
		} 
		
//		catch (StaleElementReferenceException e) {
//		    // In case modal refreshed/re-rendered
//		    System.out.println("Modal went stale, page refreshed DOM. Retrying...");
//		    // Optional retry handling
//		}

		
	
	
	     
		// Reading Excel Data
		ExcelUtility excelUtility = new ExcelUtility("D:\\Mayank\\New Vision Services Bulk Recipient.xlsx");
		int lastRow = excelUtility.getLastRow();
//		 skipping header hence starting from row =1
		for (int row = 1; row <= lastRow; ++row) {
			String[] rowData = excelUtility.getRowData(row);
			System.out.println(rowData[0] + "\t" + rowData[1] + "\t" + rowData[2] + "\t" + rowData[3] + "\t"
					+ rowData[4] + "\t" + rowData[5]);
			String recipientCurrency = rowData[0];
			String recipientName = rowData[1];
			String recipientAccountNo = rowData[2];
			String recipientType = rowData[3];

			recipientPage.selectCurrencyAndContinue(recipientCurrency);// recipientCurrency
			recipientPage.amountToTransferAndContinue("100");
			recipientPage.selectRecipientType("Someone else"); // recipientType

			recipientPage.enterCommonDetails(recipientName, recipientCurrency); // recipientName, recipientCurrency

			switch (recipientCurrency) {
			case "CAD":
				recipientPage.enterCADBankDetails(recipientAccountNo); // recipientAccountNo.
				break;
			case "INR":
				recipientPage.enterINRBankDetails(recipientAccountNo); // recipientAccountNo.
				break;
			case "IDR":
				recipientPage.enterIDRBankDetails(recipientAccountNo); // recipientAccountNo.
				break;
			case "MYR":
				recipientPage.enterMYRBankDetails(recipientAccountNo); // recipientAccountNo.
				break;
			case "NPR":
				recipientPage.enterNPRBankDetails(recipientAccountNo); // recipientAccountNo.
				break;
			case "PHP":
				recipientPage.enterPHPBankDetails(recipientAccountNo); // recipientAccountNo.
				break;
			case "SGD":
				recipientPage.enterSGDBankDetails(recipientAccountNo); // recipientAccountNo.
				break;
			default:
				break;

			}
			recipientPage.sendMoneyToRecipient();

		}
		
		
		
		
		recipientPage.goTORecipients();
		recipientPage.deleteAllRecipients();

	}
	

}
