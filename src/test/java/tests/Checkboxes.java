package tests;

import org.junit.jupiter.api.Test;
import pages.CheckboxesPage;

public class Checkboxes extends BaseTest{
    @Test
    public void testCheckboxes(){
        CheckboxesPage checkboxesPage=new CheckboxesPage(driver);
        checkboxesPage.open();
    }
}
