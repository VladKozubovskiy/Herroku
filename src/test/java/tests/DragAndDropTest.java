package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DragAndDropTest extends BaseTest {
    @Test
    @DisplayName("Перетаскивание квадрата А в В")
    public void testHerrokuTest() {
        dragPage.open();
        dragPage.dragAToB();
        assertEquals("B", dragPage.getLeftSquareText(), "Квадраты не поменялись местами");
    }
}
