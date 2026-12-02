package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class DragPage {
    private final WebDriver driver;
private final By aquareA= By.id("column-a");
private final By aquareB= By.id("column-b");
private final By leftSquareHeader= By.cssSelector("#column-a header");
    public DragPage(WebDriver driver) {
        this.driver = driver;
    }
    public void open(){
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
    }
    public void dragAToB(){
        WebElement elementA= driver.findElement(aquareA);
        WebElement elementB= driver.findElement(aquareB);
        Actions actions=new Actions(driver);
        actions.dragAndDrop(elementA,elementB).perform();
    }
    public String getLeftSquareText(){
        return driver.findElement(leftSquareHeader).getText();
    }
}
