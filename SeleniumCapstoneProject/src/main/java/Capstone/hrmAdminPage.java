package Capstone;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class hrmAdminPage {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption(
                "excludeSwitches",
                List.of("enable-automation")
        );
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--start-maximized");
        ChromeDriver driver = new ChromeDriver(options);
        try {
            driver.manage().window().maximize();
            driver.get(
                    "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
            );
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(30));
            String username = "Admin";
            String password = "admin123";
            WebElement usernameInput = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.name("username")
                    )
            );
            WebElement passwordInput = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.name("password")
                    )
            );
            Thread.sleep(2000);
            usernameInput.sendKeys(username);
            passwordInput.sendKeys(password);
            WebElement loginButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[type='submit']")
                    )
            );
            loginButton.click();
            wait.until(webDriver ->
                    !webDriver.getCurrentUrl().contains("/auth/login")
            );
            System.out.println("Login successful.");
            Thread.sleep(2000);

            WebElement pimButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[.//span[normalize-space()='PIM']]")
                    )
            );
            pimButton.click();

            wait.until(webDriver ->
                    webDriver.getCurrentUrl().contains("/pim/")
            );

            System.out.println(
                    "PIM page redirected successfully: " + driver.getCurrentUrl()
            );

            Thread.sleep(2000);
            WebElement leaveButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[.//span[normalize-space()='Leave']]")
                    )
            );
            leaveButton.click();

            wait.until(webDriver ->
                    webDriver.getCurrentUrl().contains("/leave/")
            );

            System.out.println(
                    "Leave page redirected successfully: " + driver.getCurrentUrl()
            );

            Thread.sleep(2000);
            adminMenuLink(wait).click();

            wait.until(webDriver ->
                    webDriver.getCurrentUrl().contains("/admin/")
            );

            System.out.println(
                    "Admin page redirected successfully: " + driver.getCurrentUrl()
            );
            // Username
            WebElement adminUsernameInput = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//label[normalize-space()='Username']/following::input[1]")
                    )
            );
            // Enter the Username
            adminUsernameInput.sendKeys("Tranduc123");
            // Read the actual value from the input box
            String enteredUsername = adminUsernameInput.getAttribute("value");

            System.out.println("Entered username: " + enteredUsername);

            // Open User Role dropdown
            WebElement userRoleDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath(
                                    "//label[normalize-space()='User Role']" +
                                            "/following::div[contains(@class,'oxd-select-text')][1]"
                            )
                    )
            );

            userRoleDropdown.click();
            Thread.sleep(2000);

            // Select Admin
            WebElement adminOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath(
                                    "//div[@role='listbox']" +
                                            "//div[@role='option'][.//span[normalize-space()='Admin']]"
                            )
                    )
            );

            adminOption.click();

            WebElement selectedUserRole = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath(
                                    "//label[normalize-space()='User Role']" +
                                            "/following::div[contains(@class,'oxd-select-text-input')][1]"
                            )
                    )
            );

            String selectedRole = selectedUserRole.getText();
            System.out.println("User role selected: " + selectedRole);

            Thread.sleep(2000);

            userRoleDropdown.click();
            Thread.sleep(2000);
            // Select ESS
            WebElement essOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath(
                                    "//div[@role='listbox']" +
                                            "//div[@role='option'][.//span[normalize-space()='ESS']]"
                            )
                    )
            );

            essOption.click();
            WebElement selectedESSRole = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath(
                                    "//label[normalize-space()='User Role']" +
                                            "/following::div[contains(@class,'oxd-select-text-input')][1]"
                            )
                    )
            );

            String selectedEss = selectedESSRole.getText();
            System.out.println("User role selected: " + selectedEss);

            // Employee Name
            WebElement employeeNameInput = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//label[normalize-space()='Employee Name']/following::input[1]")
                    )
            );
            Thread.sleep(2000);
            // Enter the Employee name
            employeeNameInput.sendKeys("Tran Minh Duc");
            String enteredEmployeeName = employeeNameInput.getAttribute("value");
            System.out.println("Employee name entered: " + enteredEmployeeName);

            Thread.sleep(2000);
            By toggleBtn = By.xpath(
                    "//div[contains(@class,'oxd-table-filter-header-options')]//button"
            );

            By filterArea = By.xpath(
                    "//div[contains(@class,'oxd-table-filter-area')]"
            );
            Thread.sleep(1500);
            // Click to hide
            wait.until(ExpectedConditions.elementToBeClickable(toggleBtn)).click();
            // Wait until actually hidden
            wait.until(ExpectedConditions.invisibilityOfElementLocated(filterArea));
            Thread.sleep(2000);
            // Click again to show
            wait.until(ExpectedConditions.elementToBeClickable(toggleBtn)).click();
            // Wait until actually visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(filterArea));
            Thread.sleep(2000);

            WebElement resetButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'oxd-form-actions')]//button[normalize-space()='Reset']")
                    )
            );
            resetButton.click();
            Thread.sleep(2000);

            WebElement searchButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'oxd-form-actions')]//button[normalize-space()='Search']")
                    )
            );
            searchButton.click();

            WebElement deleteButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[contains(@class,'oxd-table-card')])[4]//div[contains(@class,'oxd-table-cell-actions')]//button[1]")
                    )
            );
            deleteButton.click();
            Thread.sleep(2000);
            WebElement cancelButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'orangehrm-modal-footer')]//button[normalize-space()='No, Cancel']")
                    )
            );
            cancelButton.click();
            Thread.sleep(2000);

            WebElement editButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[contains(@class,'oxd-table-card')])[4]" +
                                    "//button[.//i[contains(@class,'bi-pencil-fill')]]")
                    )
            );
            editButton.click();
            Thread.sleep(2000);
            adminMenuLink(wait).click();
            wait.until(webDriver ->
                    webDriver.getCurrentUrl().contains("/admin/")
            );

            WebElement addButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[contains(@class, 'orangehrm-header-container')])" +
                                    "//button[contains(@class, 'oxd-button oxd-button--medium oxd-button--secondary')]")
                    )
            );
            addButton.click();
            Thread.sleep(2000);
            adminMenuLink(wait).click();
            wait.until(webDriver ->
                    webDriver.getCurrentUrl().contains("/admin/")
            );

            WebElement userManagementButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("(//nav[contains(@class, 'oxd-topbar-body-nav')])" +
                                    "//li[normalize-space()='User Management']")
                    )
            );
            userManagementButton.click();

            By byUserRoleTbl = By.xpath("//div[contains(@class, 'oxd-table-header-cell') and contains(., 'User Role')]");
            WebElement userRoleTbl = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(byUserRoleTbl)
            );
            String userRoleHeaderText = userRoleTbl.getText();
            System.out.println("User Role text: " + userRoleHeaderText);

            By byEmployeeNameTbl = By.xpath("//div[contains(@class, 'oxd-table-header-cell') and contains(., 'Employee Name')]");
            WebElement EmployeeNameTbl = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(byEmployeeNameTbl)
            );
            String employeeNameText = EmployeeNameTbl.getText();
            System.out.println("Employee Name text: " + employeeNameText);

            By byPageTitle = By.xpath("//div[contains(@class,'oxd-topbar-header-title')]");
            WebElement pageTitle = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(byPageTitle)
            );
            String titleText = pageTitle.getText();
            System.out.println("Page title: " + titleText);

            System.out.println("Close the Chrome window to end the program.");
            waitUntilBrowserIsClosed(driver);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            safeQuit(driver);
        }
    }
    private static void waitUntilBrowserIsClosed(ChromeDriver driver) {
        while (true) {
            try {
                if (driver.getWindowHandles().isEmpty()) {
                    return;
                }

                Thread.sleep(500);

            } catch (NoSuchSessionException exception) {
                // Chrome was closed manually.
                return;

            } catch (WebDriverException exception) {
                // ChromeDriver lost contact because Chrome was closed.
                return;

            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
    private static void safeQuit(ChromeDriver driver) {
        try {
            driver.quit();
        } catch (WebDriverException ignored) {
            // The browser/session was already closed manually.
        }
    }
    private static WebElement adminMenuLink(WebDriverWait wait) {
        return wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[.//span[normalize-space()='Admin']]")
                )
        );
    }
}