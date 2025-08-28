import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.Set;

public class EbayAssessmentUI {

    public static void main(String[] args) {


        // Step 1 & 2: Open browser and navigate to eBay
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        // Step 3: Search for 'book' in the SearchBox
        WebElement searchBox = driver.findElement(By.id("gh-ac"));
        searchBox.sendKeys("book");
        driver.findElement(By.id("gh-search-btn")).click();


        // Step 4: Click on the first book in the list
        WebElement firstItem = driver.findElement(By.xpath("(//ul[contains(@class,'srp-results')]//li//a[contains(@class,'su-link')])[1]"));
        firstItem.click();

        String parent_id = driver.getWindowHandle();

        Set<String> allwindows = driver.getWindowHandles();


        for (String windowhandle : allwindows) {

            if (!windowhandle.equals(parent_id)) {

                driver.switchTo().window(windowhandle);

            }


        }

        // Step 5: Click on 'Add to cart'
        WebElement addToCartBtn = driver.findElement(By.id("atcBtn_btn_1"));
        addToCartBtn.click();

        WebElement unWantedPopups = driver.findElement(By.xpath("//button[@aria-label='Close overlay']"));
        unWantedPopups.click();

        // Step 6: Verify cart count is updated
        WebElement cartCount = driver.findElement(By.xpath("//a//span[contains(@aria-label, 'Your shopping cart')]/span"));
        String itemCount = cartCount.getText();
        Assert.assertEquals(itemCount, "1", "Cart item count is not 1.");

        driver.quit();
    }


}


