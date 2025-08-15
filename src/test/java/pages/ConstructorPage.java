package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class ConstructorPage extends BasePage {

    @FindBy(xpath = "//span[text()='Булки']/..")
    private WebElement bunsTab;

    @FindBy(xpath = "//span[text()='Соусы']/..")
    private WebElement saucesTab;

    @FindBy(xpath = "//span[text()='Начинки']/..")
    private WebElement fillingsTab;

    public ConstructorPage(WebDriver driver) { super(driver); }

    @Step("Открыть конструктор")
    public ConstructorPage open() {
        // вызываем метод базовой страницы для открытия главной страницы конструктора
        super.open("");
        return this;
    }

    @Step("Выбрать вкладку 'Булки'")
    public void selectBuns() { clickElement(bunsTab); }

    @Step("Выбрать вкладку 'Соусы'")
    public void selectSauces() { clickElement(saucesTab); }

    @Step("Выбрать вкладку 'Начинки'")
    public void selectFillings() { clickElement(fillingsTab); }

    public boolean isBunsActive()     { return bunsTab.getAttribute("class").contains("current"); }
    public boolean isSaucesActive()   { return saucesTab.getAttribute("class").contains("current"); }
    public boolean isFillingsActive() { return fillingsTab.getAttribute("class").contains("current"); }
}