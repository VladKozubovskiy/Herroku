package pages;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class DragPage {
    private final SelenideElement aquareA = $("#column-a");
    private final SelenideElement aquareB = $("#column-b");
    private final SelenideElement leftSquareHeader = $("#column-a header");

    public void openPage() {
        open("/drag_and_drop");
    }

    public void dragAToB() {
        aquareA.dragAndDrop(DragAndDropOptions.to(aquareB));
    }

    public String getLeftSquareText() {
        return leftSquareHeader.getText();
    }
}
