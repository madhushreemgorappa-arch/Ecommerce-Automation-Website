package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void ecommerceFullFlowTest() throws InterruptedException {
        // 1. Launch Chrome Browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        String basePath = "file:///" + System.getProperty("user.dir") + "/src/main/resources/website/";

        // ----------------------------------------------------
        // STEP 1: Login Process
        // ----------------------------------------------------
        driver.get(basePath + "login.html");
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginButton")).click();
        
        Thread.sleep(2000); 

        // ----------------------------------------------------
        // STEP 2: Products Page & Add to Cart
        // ----------------------------------------------------
        driver.get(basePath + "products.html");
        Thread.sleep(2000);

      
        driver.findElement(By.id("btn-product-5")).click();
        System.out.println("Product 5 added to cart!");
        
        driver.findElement(By.id("btn-product-12")).click();
        System.out.println("Product 12 added to cart!");

        Thread.sleep(3000);

        // ----------------------------------------------------
        // STEP 3: View Cart Page
        // ----------------------------------------------------
        driver.get(basePath + "cart.html");
        
     
        Thread.sleep(5000);

        // ----------------------------------------------------
        // STEP 4: Close Browser
        // ----------------------------------------------------
        driver.quit();
    }
}