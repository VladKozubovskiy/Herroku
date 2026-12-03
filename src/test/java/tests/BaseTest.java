package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import pages.DragPage;

import java.time.Duration;

public class BaseTest {
    WebDriver driver;
    DragPage dragPage;

    @BeforeEach
    public void setUp() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("Start-maximized");
        //options.addArguments("headless");
        options.addArguments("incognito");
        driver = new EdgeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        dragPage = new DragPage(driver);
    }

    @AfterEach
    public void setQuit() {
        driver.quit();
    }
}
