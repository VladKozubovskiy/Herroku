package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckboxesPage {
    private final WebDriver driver;
    private final By checkbox1 = By.xpath("//*[@id='checkboxes']/input[1]");
    private final By checkbox2 = By.xpath("//*[@id='checkboxes']/input[2]");

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }

    public void clickCheckbox1() {
        driver.findElement(checkbox1).click();
    }

    public void clickCheckbox2() {
        driver.findElement(checkbox2).click();
    }
    public boolean isCheckbox1Selected(){
        return driver.findElement(checkbox1).isSelected();
    }
    public boolean isCheckbox2Selected() {
        return driver.findElement(checkbox1).isSelected();
    }
}