package com.example.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.lang.Thread;

public class stayDetermine {

    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        Thread.sleep(2000);

        driver.get("https://stay-determined-frontend.onrender.com/");

                Thread.sleep(2000);


WebElement getStartedLink = driver.findElement(By.linkText("Get Started"));
getStartedLink.click();

        Thread.sleep(2000);


System.out.println("This is Signup Page");

WebElement name = driver.findElement(By.id("name"));
name.sendKeys("Ashnur");

        Thread.sleep(2000);

WebElement phone = driver.findElement(By.id("phone"));
phone.sendKeys("7623412345");

        Thread.sleep(2000);

WebElement email = driver.findElement(By.id("email"));
email.sendKeys("Ashnur@gmail.com");

        Thread.sleep(2000);

WebElement password = driver.findElement(By.id("password"));
password.sendKeys("Ashnur123");

        Thread.sleep(2000);

WebElement confirmPassword = driver.findElement(By.id("confirmpassword"));
confirmPassword.sendKeys("Ashnur123");

        Thread.sleep(2000);

WebElement signClick = driver.findElement(By.cssSelector("button.bg-orange-700"));
signClick.click();

        Thread.sleep(10000);

if (driver.getTitle().contains("Stay Determined"))
{
System.out.println("Signup successful");
}
else
{
    System.err.println("Invalid Data");
}

System.out.println("This is Login page");

        Thread.sleep(2000);

WebElement loginPhone = driver.findElement(By.id("phone"));
loginPhone.sendKeys("7623412345");

        Thread.sleep(2000);

WebElement loginPassword = driver.findElement(By.id("password"));
loginPassword.sendKeys("Ashnur123");

        Thread.sleep(2000);

        if (driver.getTitle().contains("Dashboard"))
{
System.out.println("Login successful");
}
else
{
    System.err.println("Invalid Credentials");

}
        driver.quit();
    }
}
