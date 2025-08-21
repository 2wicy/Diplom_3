package util;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
    public static WebDriver create() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*","--disable-dev-shm-usage","--no-sandbox");
        switch (browser) {
            case "yabro":
            case "yandex":
            case "ya":
                String yaPath = System.getProperty("yandex.binary", System.getenv().getOrDefault("YANDEX_BROWSER_BINARY", ""));
                if (yaPath == null || yaPath.isEmpty()) {
                    throw new IllegalArgumentException("Укажите путь к бинарнику Яндекс.Браузера через -Dyandex.binary=/path/to/browser");
                }
                options.setBinary(yaPath);
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(options);
            default:
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(options);
        }
    }
}
