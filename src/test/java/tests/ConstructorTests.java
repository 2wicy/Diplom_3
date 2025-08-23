package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Конструктор")
@Feature("Вкладки разделов")
public class ConstructorTests extends BaseTest {

    // небольшой поллинг до 3 сек, пока вкладка не станет активной
    private void waitTab(java.util.function.BooleanSupplier cond) {
        long end = System.currentTimeMillis() + 3000;
        while (System.currentTimeMillis() < end) {
            if (cond.getAsBoolean()) return;
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
        }
    }

    @Test
    @Story("Переход к разделу «Соусы»")
    @DisplayName("Вкладка «Соусы» становится активной")
    void saucesTabBecomesActive() {
        MainPage main = new MainPage(driver);
        main.clickSaucesTab();
        waitTab(main::isSaucesActive);
        assertTrue(main.isSaucesActive(), "Вкладка «Соусы» должна стать активной");
    }

    @Test
    @Story("Переход к разделу «Начинки»")
    @DisplayName("Вкладка «Начинки» становится активной")
    void toppingsTabBecomesActive() {
        MainPage main = new MainPage(driver);
        main.clickToppingsTab();
        waitTab(main::isToppingsActive);
        assertTrue(main.isToppingsActive(), "Вкладка «Начинки» должна стать активной");
    }

    @Test
    @Story("Переход к разделу «Булки»")
    @DisplayName("Вкладка «Булки» становится активной")
    void bunsTabBecomesActive() {
        MainPage main = new MainPage(driver);
        main.clickBunsTab();
        waitTab(main::isBunsActive);
        assertTrue(main.isBunsActive(), "Вкладка «Булки» должна стать активной");
    }
}