package test;

import hooks.Hooks;
import org.testng.annotations.Test;
import page.MainPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FunctionalTest extends Hooks {

    @Test
    public void selectCoffeeProduct() {

        MainPage mainPage = new MainPage(page);

        mainPage.rejectCookies();

        mainPage.selectBeverages();

        mainPage.selectCoffee();

        assertThat(mainPage.getOptionTitle()).hasText("Kahve");

        assertThat(mainPage.getSelectedProduct()).isVisible();

        mainPage.clickProduct();
    }
}