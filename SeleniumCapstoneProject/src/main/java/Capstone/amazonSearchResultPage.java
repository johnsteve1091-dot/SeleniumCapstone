package Capstone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

public class amazonSearchResultPage {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        String account = UUID.randomUUID().toString();
        String email = account + "@example.com";
        options.setExperimentalOption(
                "excludeSwitches",
                List.of("enable-automation")
        );
        ChromeDriver driver = new ChromeDriver(options);
        try {
            driver.manage().window().maximize();
            driver.get("https://www.amazon.com/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            //4
            WebElement searchInput = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//input[@id='twotabsearchtextbox']")
                    )
            );
            searchInput.sendKeys("Addidas");
            WebElement searchBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//input[@id='nav-search-submit-button']")
                    )
            );
            searchBtn.click();
            //1
            By byProductImage = By.xpath("(//div[@data-component-type='s-search-result']//span[@data-component-type='s-product-image']//img)[1]");
            WebElement productImage = wait.until(ExpectedConditions.visibilityOfElementLocated(byProductImage));
            if (productImage.isDisplayed()) {
                System.out.println("Product Image is found and displayed.");
            }
            //2
            By byListPrice = By.xpath("((//div[@data-component-type='s-search-result'])[2]//div[starts-with(@aria-hidden,'List:')])[1]");
            WebElement listPrice = wait.until(ExpectedConditions.visibilityOfElementLocated(byListPrice));
            if (listPrice.isDisplayed()) {
                System.out.println("List Price is found and displayed.");
            }
            //3
            By byPrice = By.xpath("((//div[@data-component-type='s-search-result'])[2]//span[contains(@class,'a-price')])[1]");
            WebElement Price = wait.until(ExpectedConditions.visibilityOfElementLocated(byPrice));
            if (Price.isDisplayed()) {
                System.out.println("Price is found and displayed.");
            }
            //5
            By byCart = By.xpath("//*[@id='nav-cart']");
            WebElement cart = wait.until(ExpectedConditions.visibilityOfElementLocated(byCart));
            if (cart.isDisplayed()) {
                System.out.println("Cart is found and displayed.");
            }
            //8
            By byProductName = By.xpath("(//a[contains(@class,'a-link-normal s-line-clamp-4 s-link-style a-text-normal')])[2]");
            WebElement productName = wait.until(ExpectedConditions.visibilityOfElementLocated(byCart));
            if (productName.isDisplayed()) {
                System.out.println("Product Name is found and displayed.");
            }
            //9
            By byDeliveryDate = By.xpath("(//div[contains(@class,'a-column a-span12')])[3]");
            WebElement deliveryDate = wait.until(ExpectedConditions.visibilityOfElementLocated(byDeliveryDate));
            if (deliveryDate.isDisplayed()) {
                System.out.println("Delivery Date is found and displayed.");
            }
        } finally {
            driver.quit();
        }
    }
}
