package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class CheckboxesPage {

    private final SelenideElement checkbox1 = $x("//*[@id='checkboxes']/input[1]");
    private final SelenideElement checkbox2 = $x("//*[@id='checkboxes']/input[2]");

    public void openPage() {
        open("/checkboxes");
    }

    public void clickCheckbox1() {
        checkbox1.click();
    }

    public void clickCheckbox2() {
        checkbox2.click();
    }

    public boolean isCheckbox1Selected() {
        return checkbox1.isSelected();
    }

    public boolean isCheckbox2Selected() {
        return checkbox2.isSelected();
    }
}
