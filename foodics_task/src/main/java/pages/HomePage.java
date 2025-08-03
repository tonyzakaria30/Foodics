
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
    WebDriver driver;

    private By allMenu = By.xpath("//a[@id='nav-hamburger-menu']");
    private By seeAllBtn = By.xpath("//a[@class='hmenu-item hmenu-compressed-btn']");
    private By videoGameBtn = By.xpath("//a[@data-menu-id='16']");
    private By allVideoGamesBtn = By.xpath("//a[contains(@href,'/browse.html?node=18022560031&ref_=nav_em_vg_all_0_2_16_2')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAllMenu() {
        driver.findElement(allMenu).click();
    }
    public void seeAllBtnClick() {
        driver.findElement(seeAllBtn).click();
    }
    public void videoGameBtnClick() {driver.findElement(videoGameBtn).click();}
    public void allVideoGameBtnClick() {
        WebElement element = driver.findElement(allVideoGamesBtn);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);}
}
