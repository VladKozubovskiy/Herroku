package pages;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

public class DragPage {
    private final SelenideElement aquareA = $("#column-a");
    private final SelenideElement aquareB = $("#column-b");
    private final SelenideElement leftSquareHeader = $("#column-a header");

    @Step("Открыть страницу drag_and_drop")
    public void openPage() {
        open("/drag_and_drop");
    }

    @Step("Перетащить квадрат А на место квадрата В")
    public void dragAToB() {
        aquareA.dragAndDrop(DragAndDropOptions.to(aquareB));
    }

    @Step("Текст заголовка левого квадрата ")
    public String getLeftSquareText() {
        return leftSquareHeader.getText();
    }
}
