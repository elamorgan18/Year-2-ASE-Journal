package uk.ac.cf.spring.ase_journal_project.ui_tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.Objects;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.annotation.DirtiesContext;

//@SpringBootTest(webEnvironment = WebEnvironment.DEFINED_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class LoginUITest {

    @LocalServerPort
    private int port;

    private static WebDriver driver;

    @BeforeAll
    static void setupClass() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

    }

    @AfterAll
    static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testLoginPageIsDisplayedWhenAProtectedPageIsRequested()
            throws InterruptedException {
        // Try to access a protected page
        //driver.get("http://localhost:8080/journal"); // You can use this line if you have @SpringBootTest(webEnvironment = WebEnvironment.DEFINED_PORT) above.
        driver.get("http://localhost:" + port + "/journal");


        // Check that we get redirected to the login page
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("/login"));


    }



    @Test
    void testLoginAsAdminSuccess()
            throws InterruptedException { // Remove the throws InterruptedException if you remove Thread.sleep
        driver.get("http://localhost:" + port + "/login");

        // locate fields by id and send in some data
        driver.findElement(By.id("username")).sendKeys("admin_user");
        driver.findElement(By.id("password")).sendKeys("admin");

        Thread.sleep(2000);

        driver.findElement(By.id("loginButton")).click();

        // Check that we are redirected to the admin user's home page
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("/admin/home"));

        Thread.sleep(2000);
    }

    @Test
    void testLoginAsStandardUserSuccess() throws InterruptedException {
        driver.get("http://localhost:" + port + "/login");

        // Fill in valid standard user credentials
        driver.findElement(By.id("username")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("user");

        Thread.sleep(2000);

        // Click the login button
        driver.findElement(By.id("loginButton")).click();

        // Check that we are redirected to the user's home page
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("/journal"));


        Thread.sleep(2000);
    }

    @Test
    void testLoginAsAdminWrongPassword()
            throws InterruptedException { // Remove the throws InterruptedException if you remove Thread.sleep{
        driver.get("http://localhost:" + port + "/login");

        driver.findElement(By.id("username")).sendKeys("admin_user");
        driver.findElement(By.id("password")).sendKeys("something");
        driver.findElement(By.id("loginButton")).click();

        // Check for the error message on the page
        WebElement error = driver.findElement(By.id("login-invalid-error"));
        String errorText = error.getText();
        assertTrue(error.isDisplayed());
        assertEquals("Invalid username or password. Please try again.", errorText);

        Thread.sleep(2000);

    }
}
