package com.example.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRM {
    public static void main(String args []) throws InterruptedException
    {

    // Launch Chrome browser
WebDriver driver = new ChromeDriver();

 // Maximize window
driver.manage().window().maximize();

Thread.sleep(2000); // wait 2 seconds

 // Open OrangeHRM demo site
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

Thread.sleep(3000); // wait 3 seconds

WebElement username = driver.findElement(By.name("username"));
username.sendKeys("Admin");

Thread.sleep(1000); // wait 3 seconds

WebElement password = driver.findElement(By.name("password"));
password.sendKeys("admin123");

Thread.sleep(1000); // wait 3 seconds


// WebElement loginBtn = driver.findElement(By.className("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button"));     -- wrong class name

// WebElement loginBtn = driver.findElement(By.className("orangehrm-login-button"));  -- exact class name without spaces

// WebElement loginBtn = driver.findElement(By.cssSelector("#app > div.orangehrm-login-layout > div > div.orangehrm-login-container > div > div.orangehrm-login-slot > div.orangehrm-login-form > form > div.oxd-form-actions.orangehrm-login-action > button"));   -- direct copy in inspect element and it's working but it's very long text or unneccessary data

// WebElement loginBtn = driver.findElement(By.cssSelector("button.orangehrm-login-button"));  -- with the use of css selector (input and class name)

// WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));  -- with the use of xpath (input and type)

// WebElement loginBtn = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));    -- with the use of xpath (relative path - partially path)       

WebElement loginBtn = driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));  
loginBtn.click();           

// 
Thread.sleep(2000); // wait 3 seconds


if (driver.getTitle().contains("OrangeHRM"))
{
    System.out.println("passed");
}
else
{
     System.err.println("failed");
}

// Close Browser
driver.quit();
    }
}
