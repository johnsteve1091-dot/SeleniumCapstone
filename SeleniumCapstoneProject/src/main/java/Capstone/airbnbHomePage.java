package Capstone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

public class airbnbHomePage {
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
            driver.get("https://www.airbnb.com/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            //1
            By byHomePageLogo = By.xpath("//div[contains(@class, 'l10sdlqs atm_9s_glywfm atm_9s_1ulexfb__1v156lz dir dir-ltr')]");
            WebElement homePageLogo = wait.until(ExpectedConditions.visibilityOfElementLocated(byHomePageLogo));
            if (homePageLogo.isDisplayed()) {
                System.out.println("Home page logo is found and displayed.");
            }
            //2
            By byNavHeaderHome = By.xpath("//a[@role='tab' and .//span[normalize-space()='Homes']]");
            WebElement navHeaderHome = wait.until(ExpectedConditions.visibilityOfElementLocated(byNavHeaderHome));
            if (navHeaderHome.isDisplayed()) {
                System.out.println("Navigation Header Homes is found and displayed.");
            }
            //3
            By byNavHeaderExp = By.xpath("//a[@role='tab' and .//span[normalize-space()='Experiences']]");
            WebElement navHeaderExp = wait.until(ExpectedConditions.visibilityOfElementLocated(byNavHeaderExp));
            if (navHeaderExp.isDisplayed()) {
                System.out.println("Navigation Header Experiences is found and displayed.");
            }
            //4
            By byProfile = By.xpath("//button[@aria-label='Main navigation menu']");
            WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(byNavHeaderExp));
            if (profile.isDisplayed()) {
                System.out.println("Profile is found and displayed.");
            }
            //5
            By bySearchWhere = By.xpath("//input[@placeholder='Search destinations']/ancestor::div[.//div[normalize-space()='Where']][1]");
            WebElement searchWhere = wait.until(ExpectedConditions.visibilityOfElementLocated(bySearchWhere));
            if (searchWhere.isDisplayed()) {
                System.out.println("Where Search Bar is found and displayed.");
            }
            //6
            By bySearchWhen = By.xpath("//*[normalize-space()='When']/parent::*[.//*[normalize-space()='Add dates']]");
            WebElement searchWhen = wait.until(ExpectedConditions.visibilityOfElementLocated(bySearchWhen));
            if (searchWhen.isDisplayed()) {
                System.out.println("When Search Bar is found and displayed.");
            }
            //7
            By bySearchWho = By.xpath("//*[normalize-space()='Who']/parent::*[.//*[normalize-space()='Add guests']]");
            WebElement searchWho = wait.until(ExpectedConditions.visibilityOfElementLocated(bySearchWho));
            if (searchWhen.isDisplayed()) {
                System.out.println("Who Search Bar is found and displayed.");
            }
            By byGotItBtn = By.xpath("//*[@role='dialog']//button[normalize-space()='Got it']");
            WebElement gotItBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(byGotItBtn));
            gotItBtn.click();
            searchWho.click();
            //8
            By byReduceAdult = By.xpath("//button[@aria-label='Decrease Adults']");
            WebElement reduceAdult = wait.until(ExpectedConditions.visibilityOfElementLocated(byReduceAdult));
            if (reduceAdult.isDisplayed()) {
                System.out.println("Reduce Adult Button is found and displayed.");
            }
            //9
            By byIncreaseAdult = By.xpath("//button[@aria-label='Increase Adults']");
            WebElement increaseAdult = wait.until(ExpectedConditions.visibilityOfElementLocated(byIncreaseAdult));
            if (increaseAdult.isDisplayed()) {
                System.out.println("Increase Adult Button is found and displayed.");
            }
        } finally {
            driver.quit();
        }
    }
}
