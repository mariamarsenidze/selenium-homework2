import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement enableButton = driver.findElement(By.xpath("//form[@id='input-example']/button"));
        enableButton.click();



        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),\"It's enabled!\")]")));
        System.out.println("შეყვანის ველი გააქტიურდა და ტექსტი ჩანს");



        wait.until(ExpectedConditions.textToBe(By.xpath("//form[@id='input-example']/button"), "Disable"));
        System.out.println("ღილაკის ტექსტი წარმატებით შეიცვალა");

        WebElement inputBootcamp = driver.findElement(By.xpath("//*[@id=\"input-example\"]/input"));
        inputBootcamp.sendKeys("Bootcamp");
        inputBootcamp.clear();


        driver.get("http://the-internet.herokuapp.com/drag_and_drop");

        WebElement columnA = driver.findElement(By.id("column-a"));
        WebElement columnB = driver.findElement(By.id("column-b"));


        columnA.getLocation();
        columnB.getLocation();


        if (columnA.getLocation().getY() == columnB.getLocation().getY()) {
            System.out.println("სვეტები A და B წარმატებით არიან გასწორებული");
        } else {
            System.out.println("სვეტები A და B არ არიან გასწორებული");
        }

        driver.quit();
    }
}