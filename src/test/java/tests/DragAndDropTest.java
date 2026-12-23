package tests;

import org.testng.annotations.Test;

public class DragAndDropTest extends BaseTest {
    @Test(description = "Перетаскивание квадрата А в В")
    public void testHerrokuTest() {
        dragPage.openPage();
        dragPage.dragAToB();
        softly.assertEquals(dragPage.getLeftSquareText(), "B", "Квадраты не поменялись местами");
        softly.assertAll();
    }
}
