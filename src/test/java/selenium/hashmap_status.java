package selenium;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class hashmap_status {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();   // ✅ FIXED

        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://stage.mdgomnia.com/login");

        driver.findElement(By.xpath("//input[@type='text']"))
              .sendKeys("pijus.ghosh@yopmail.com");

        driver.findElement(By.xpath("//input[@type='password']"))
              .sendKeys("Abc@123456789");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);

        driver.findElement(By.xpath("//button[@class='launch_button']")).click();
        driver.findElement(By.xpath("(//a[@class='nav-link menu-link menu-icon'])[1]")).click();
        Thread.sleep(3000);

        driver.findElement(By.xpath("(//li[@class='nav-item submenu-icon'])[1]")).click();
        Thread.sleep(3000);

        List<WebElement> status_list = driver.findElements(
                By.xpath("//div[@role='cell' and @data-column-id='6']//span")
        );

        HashMap<String, Integer> status_map = new HashMap<>();

        for (WebElement status : status_list) {
            String status_text = status.getText().trim();

            if (!status_text.isEmpty()) {
                if (status_map.containsKey(status_text)) {
                    status_map.put(status_text, status_map.get(status_text) + 1);
                } else {
                    status_map.put(status_text, 1);
                }
            }
        }

        for (String key : status_map.keySet()) {
            System.out.println(key + "....." + status_map.get(key));
        }

        Thread.sleep(3000);
        driver.quit();
    }
}
