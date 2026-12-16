package tests;

import org.testng.annotations.Test;
import pages.CheckboxesPage;

public class CheckboxesTest extends BaseTest {
    @Test(description = "Проверка работы чекбоксов")
    public void testCheckboxes() {
        CheckboxesPage checkboxesPage = new CheckboxesPage();
        checkboxesPage.openPage();
        // первый снят 2 выбран
        softly.assertFalse(checkboxesPage.isCheckbox1Selected(), "Первый чекбокс должен быть снят");
        softly.assertTrue(checkboxesPage.isCheckbox2Selected(), "Второй чекбокс должен быть выбран");
        //кликаем по обоим и проверяем что состояние не поменялось
        checkboxesPage.clickCheckbox1();
        checkboxesPage.clickCheckbox2();
        softly.assertTrue(checkboxesPage.isCheckbox1Selected(), "Первый чекбокс не выбрался");
        softly.assertFalse(checkboxesPage.isCheckbox2Selected(), "Второй чекбокс не снялся");
        softly.assertAll();
    }
}
