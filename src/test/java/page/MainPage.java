package page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class MainPage {

    private final Locator rejectButton;
    private final Locator beveragesButton;
    private final Locator coffeeButton;
    private final Locator optionTitle;
    private final Locator selectedProduct;
    private final Locator titleOfProduct;

    public MainPage(Page page) {

        rejectButton = page.getByLabel("Tümünü Reddet");

        beveragesButton = page.getByAltText(
                "Su & İçecek",
                new Page.GetByAltTextOptions().setExact(true));

        coffeeButton = page.locator(
                "//span[@data-testid='text' and text()='Kahve']");

        optionTitle = page.locator(
                "//h5[@data-testid='title' and text()='Kahve']");

        selectedProduct = page.locator(
                "(//span[@data-testid='text' and contains(text(), 'Kahve')])[4]");

        titleOfProduct = page.locator(
                "//figure[@title='Kurukahveci Mehmet Efendi Türk Kahvesi Teneke Ambalaj']");
    }

    public void rejectCookies() {
        rejectButton.click();
    }

    public void selectBeverages() {
        beveragesButton.click();
    }

    public void selectCoffee() {
        coffeeButton.click();
    }

    public Locator getOptionTitle() {
        return optionTitle;
    }

    public Locator getSelectedProduct() {
        return selectedProduct;
    }

    public void clickProduct() {
        titleOfProduct.click();
    }
}