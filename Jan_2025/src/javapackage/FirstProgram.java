package javapackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstProgram {

	public static void main(String[] args) throws Exception {
		System.out.println("Hello World!!!:)");
		System.setProperty("webdriver.chrome.driver", "F:\\Selenium webdriver\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
//driver.get("https://www.google.com/");
//driver.manage().window().maximize();
//Thread.sleep(2000);
driver.navigate().to("https://www.airindia.com/");
driver.findElement(By.xpath("//div[@class='header-item item-right']//button[@aria-label='search-button']//*[name()='svg']")).click();
//Element element = driver.findElement(By.name("q"));
//element.sendKeys("Mobile");
 //WebElement element1=driver.findElement(By.xpath("//a[@aria-label='Mobiles']//div//div[@class='YBLJE4']"));
 //element1.click();
 //* element.click(); WebElement
 //* element1=driver.findElement(By.xpath("//a[normalize-space()='Gaming']"));
 //* element1.click(); WebElement element2=driver.findElement(By.
 //* xpath("//a[normalize-space()='Gaming Consoles']")); element2.click();
 //*/
Thread.sleep(2000);
//driver.navigate().refresh();
//Thread.sleep(2000);
//driver.navigate().back();
//Thread.sleep(2000);
//driver.navigate().forward();
//Thread.sleep(2000);
//driver.getCurrentUrl();
//System.out.println("Current URL is"+driver.getCurrentUrl());
//Thread.sleep(2000);
//driver.getTitle();
//System.out.println("Title is:"+driver.getTitle());
//Thread.sleep(2000);
/*
 * driver.get("https://www.amazon.in/"); WebElement
 * button=driver.findElement(By.id("#nav-hamburger-menu")); button.click();
 * System.out.println("Button Clicked"); WebElement
 * element=driver.findElement(By.
 * xpath("//a[@class='hmenu-item']//div[contains(text(),'Fire TV')]"));
 * element.click();
 */
driver.close();
System.out.println("Broweser closed Successfully");


	}

}
