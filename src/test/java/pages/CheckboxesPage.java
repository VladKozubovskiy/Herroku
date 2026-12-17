package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

public class CheckboxesPage {

    private final SelenideElement checkbox1 = $x("//*[@id='checkboxes']/input[1]");
    private final SelenideElement checkbox2 = $x("//*[@id='checkboxes']/input[2]");

    @Step("Открыть страницу checkboxes")
    public void openPage() {
        open("/checkboxes");
    }

    @Step("Кликнуть по первому чекбоксу")
    public void clickCheckbox1() {
        checkbox1.click();
    }

    @Step("Кликнуть по второму чекбоксу")
    public void clickCheckbox2() {
        checkbox2.click();
    }

    @Step("Проверить ,выбран ли первый чекбокс")
    public boolean isCheckbox1Selected() {
        return checkbox1.isSelected();
    }

    @Step("Проверить ,выбран ли второй чекбокс")
    public boolean isCheckbox2Selected() {
        return checkbox2.isSelected();
    }
}
