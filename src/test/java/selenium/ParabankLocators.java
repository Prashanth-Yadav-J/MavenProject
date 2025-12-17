package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParabankLocators {
	WebDriver driver = new ChromeDriver();
	{

		// Navigate to parabank URL
		driver.get("https://parabank.parasoft.com/parabank/index.htm");

		// 1.Logo

		// xpath
		driver.findElement(By.xpath("//img[@title='ParaBank']"));

		// classname
		driver.findElement(By.className("logo"));

		// 2.Caption

		// classname
		driver.findElement(By.className("caption"));

		// linktext
		driver.findElement(By.linkText("Experience the difference"));

		// 3.Solutions

		// xpath
		driver.findElement(By.xpath("//li[@class='Solutions']"));

		// 4.About us

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[2]/ul/li[2]/a"));

		// 5.Services

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[2]/ul/li[3]/a"));

		// 6.Products

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[2]/ul/li[4]/a"));

		// 7.Locations

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[2]/ul/li[5]/a"));

		// 8.Admin Page

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[2]/ul/li[6]/a"));

		// 9.Home Icon

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[2]/ul[2]/li[1]"));

		// 10.About Us Icon

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[2]/ul[2]/li[2]"));

		// 11.Contact icon

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[2]/ul[2]/li[3]"));

		// 12.Customer Login text

		// xpath
		driver.findElement(By.xpath("//h2[text()='Customer Login']"));

		// 13.Username text

		// xpath
		driver.findElement(By.xpath("//b[text()='Username']"));

		// 14.Username textbox

		// xpath
		driver.findElement(By.xpath("//input[@name='username']"));

		// 15.Password text

		// xpath
		driver.findElement(By.xpath("//b[text()='Password']"));

		// 16.Password textbox

		// xpath
		driver.findElement(By.xpath("//input[@name='password']"));

		// 17.Forgot login info? hyperlink

		// xpath
		driver.findElement(By.xpath("//a[contains(text(),'Forgot login info?')]"));

		// 18.Register hyperlink

		// xpath
		driver.findElement(By.xpath("//a[contains(text(),'Register')]"));

		// 19.ATM Card Image

		// xpath
		driver.findElement(By.xpath("//span[@class='services']"));

		// 20.Latest News Image

		// xpath
		driver.findElement(By.xpath("//h4[text()='Latest News']"));

		// 21.Read More Hyperlink

		// xpath
		driver.findElement(By.xpath("/html/body/div/div[3]/div[2]/p/a[1]"));

		// 22.ATM Services Text

		// xpath
		driver.findElement(By.xpath("//li[@class='captionone']"));

		// 23.Withdraw Funds hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='Withdraw Funds']"));

		// 24.Transfer Funds hyperlink

		// xpath
		driver.findElement(By.linkText("Transfer Funds"));

		// 25.Checkbalances hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='Check Balances']"));

		// 26.Make Deposits hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='Make Deposits']"));

		// 27.Online Services hyperlink

		// xpath
		driver.findElement(By.xpath("//li[@class='captiontwo']"));

		// 28.Bill Pay hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='Bill Pay']"));

		// 29.Account History hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='Account History']"));

		// 30.Transfer Funds hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='Transfer Funds']"));

		// 31.Current date text

		// xpath
		driver.findElement(By.xpath("//li[@class='captionthree']"));

		// 32.ParaBank Is Now Re-Opened hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='ParaBank Is Now Re-Opened']"));

		// 33.New! Online Bill Pay hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='New! Online Bill Pay']"));

		// 34.New! Online Account Transfers hyperlink

		// xpath
		driver.findElement(By.xpath("//a[text()='New! Online Account Transfers']"));

		// 35.Home Footer Section

		// xpath
		driver.findElement(By.xpath("/html/body/div[2]/div/ul/li[1]"));

		// 36.About us Footer Section

		// xpath
		driver.findElement(By.xpath("/html/body/div[2]/div/ul/li[2]"));

		// 37.Services Footer Section

		// xpath
		driver.findElement(By.xpath("/html/body/div[2]/div/ul/li[3]"));

		// 39.Products Footer Section

		// xpath
		driver.findElement(By.xpath("/html/body/div[2]/div/ul/li[4]"));

		// 40.Locations Footer Section

		// xpath
		driver.findElement(By.xpath("/html/body/div[2]/div/ul/li[5]"));

		// 41.Forum Footer Section

		// xpath
		driver.findElement(By.xpath("/html/body/div[2]/div/ul/li[6]"));

		// 42.Sitemap Footer Section

		// xpath
		driver.findElement(By.xpath("/html/body/div[2]/div/ul/li[7]"));

		// 43.Contact Us Footer Section

		// xpath
		driver.findElement(By.xpath("/html/body/div[2]/div/ul/li[8]"));

		// 44.copyright Footer Section

		// xpath
		driver.findElement(By.xpath("//p[@class='copyright']"));

		// 45.Visit us Footer Section

		// xpath
		driver.findElement(By.xpath("//ul[@class='visit']"));

	}
}
