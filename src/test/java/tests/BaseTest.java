package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;
import pages.DragPage;

import java.time.Duration;

import static com.codeborne.selenide.WebDriverRunner.clearBrowserCache;

public class BaseTest {
    protected DragPage dragPage;
    protected SoftAssert softly;

    @BeforeMethod
    public void setUp() {
        Configuration.browser = "Edge";
        Configuration.baseUrl = "https://the-internet.herokuapp.com";
        Configuration.timeout = 50000;
        Configuration.browserSize = "1920x1080";
        EdgeOptions options = new EdgeOptions();
        options.addArguments("incognito");
        Configuration.browserCapabilities = options;
        Configuration.pageLoadStrategy="eager";
        dragPage = new DragPage();
        softly = new SoftAssert();
    }

    @AfterMethod
    public void setQuit() {
        clearBrowserCache();
        Selenide.closeWebDriver();
    }
}
