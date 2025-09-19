package com.example.demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class OrangeHRM_testng {
    WebDriver driver;

@BeforeClass
public void setUp()
{
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
}


@Test
public void loginTest()
{
    WebElement username = driver.findElement(By.name("username"));
    username.sendKeys("Admin");

    WebElement password = driver.findElement(By.name("password"));
    password.sendKeys("admin123");

    WebElement loginBtn = driver.findElement(By.className("orangehrm-login-button"));  loginBtn.click();

// Assertion: verify Dashboard page is loaded
    Assert.assertTrue(driver.getTitle().contains("OrangeHRM"), "Login failed! Title mismatch.");
}


@AfterClass
public void tearDown()
{
    driver.quit();
}
    
}
