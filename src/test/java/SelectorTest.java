import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class SelectorTest {

    @Test
    public void findElements() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testeroprogramowania.github.io/selenium/basics.html");
        WebElement clickOnMeButton = driver.findElement(By.id("clickOnMe"));
        WebElement inputField = driver.findElement(By.name("fname"));
        driver.findElements(By.className("topSecret"));
        List<WebElement> allInputs = driver.findElements(By.tagName("input"));
        System.out.println(allInputs.size());


    }
}
