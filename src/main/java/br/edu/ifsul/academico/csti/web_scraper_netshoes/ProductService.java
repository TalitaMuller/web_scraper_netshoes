package br.edu.ifsul.academico.csti.web_scraper_netshoes;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Service;
import java.time.Duration;

@Service
public class ProductService {

    public ProductModel getProductDetails(String url) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get(url);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            String title = driver.findElement(By.cssSelector("h1.product-name")).getText();

            WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("saleInCents-value")));
            String price = priceElement.getText().trim();

            String imageUrl = driver.findElement(By.cssSelector("img.carousel-item-figure__image")).getAttribute("src");

            String description = driver.findElement(By.cssSelector("div.feature__main-content")).getText();

            return new ProductModel(title, price, description, imageUrl);

        } catch (Exception e) {
            System.err.println("Erro ao usar Selenium: " + e.getMessage());
            return null;
        } finally {
            driver.quit();
        }
    }
}