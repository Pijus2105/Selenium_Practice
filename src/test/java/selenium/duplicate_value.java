package selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class duplicate_value {

    public static void main(String[] args) {
        
       WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.mobiscroll.com/select/country-picker");
//
        driver.manage().window().maximize();
//
        Select country = new Select(driver.findElement(By.xpath("//input[@id='demo155-country-picker']")));
        
        List<WebElement> options = country.getOptions();
        HashSet<String> unique=new HashSet<>();
        
        for(WebElement option : options) {
        	if(!unique.add(option.getText())) {
        		Assert.fail("Fail Assert : " + option.getText());
        	}
        }
        
    }
    
}
