import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class cssSelectors {

    @Test
    public void cssSelectors(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://testeroprogramowania.github.io/selenium/basics.html");
        // BY ID
        driver.findElement(By.cssSelector("#clickOnMe"));
        // BY CLASS
        driver.findElement(By.cssSelector(".topSecret"));
        // BY TAG NAME
        driver.findElement(By.cssSelector("input")).sendKeys("KOZEL");
        // BY NAME,HREF<CLASS
        driver.findElements(By.cssSelector("[name = 'fname']"));

        // ALL
        driver.findElement(By.cssSelector("*"));
        // Все соседи
        driver.findElement(By.cssSelector("label ~ form"));
        //Первый сосед
        driver.findElement(By.cssSelector("label + form"));
        // Первый вложенный #container > ul
        driver.findElement(By.cssSelector("#container > ul"));
        // Все вложенные
        driver.findElement(By.cssSelector("#container  ul"));

//        driver.get("https://www.google.com/?hl=pl");
//        driver.findElement(By.cssSelector("button#L2AGLb")).click();

    }
}
