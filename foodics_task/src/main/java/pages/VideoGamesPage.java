
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class VideoGamesPage {
    WebDriver driver;

    private By freeShippingCheckBox = By.xpath("//input[@id='apb-browse-refinements-checkbox_0']");
  //  private By newItemCheckBox = By.xpath("");

    public VideoGamesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setFreeShippingCheckBox() {
        WebElement element = driver.findElement(freeShippingCheckBox);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);}
    }

