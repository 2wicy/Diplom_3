package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Конструктор")
@Feature("Вкладки разделов")
public class ConstructorTests extends BaseTest {

    // маленький помощник ожидания активности вкладки (до ~3 секунд)
    private void waitTab(java.util.function.BooleanSupplier cond) {
        long end = System.currentTimeMillis() + 3000;
        while (System.currentTimeMillis() < end) {
            if (cond.getAsBoolean()) return;
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
        }
    }

    @Test
    @Story("Переходы по вкладкам")
    @DisplayName("Булки / Соусы / Начинки активируются")
    void tabsWork() {
        MainPage main = new MainPage(driver);

        main.clickSaucesTab();
        waitTab(main::isSaucesActive);
        assertTrue(main.isSaucesActive(), "Вкладка Соусы должна стать активной");

        main.clickToppingsTab();
        waitTab(main::isToppingsActive);
        assertTrue(main.isToppingsActive(), "Вкладка Начинки должна стать активной");

        main.clickBunsTab();
        waitTab(main::isBunsActive);
        assertTrue(main.isBunsActive(), "Вкладка Булки должна стать активной");
    }
}