package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class FreeShippingPage {
    WebDriver driver;

    private By newItemCheckBox = By.xpath("//li[@id='p_n_condition-type/28071525031']//a");
    private By sortButton = By.xpath("//span[@class='a-button a-button-dropdown a-button-small']");
    private By sortingDescending = By.xpath("//a[@id='s-result-sort-select_2']");
    private By selectLocator = By.xpath("//select[@id='s-result-sort-select']");
    private By sliderLocator = By.xpath("//input[@id='p_36/range-slider_slider-item_upper-bound-slider']");
    private By priceLocator = By.xpath("//span[@data-component-id='2']//span[@class='a-price-whole']");
    private By nextPage = By.xpath("(//li[@class='s-list-item-margin-right-adjustment'])[2]");
    private By cartItems = By.xpath("//div[@data-bundleitem='absent']");

    public FreeShippingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void applyNewItemFilter() {
        driver.findElement(newItemCheckBox).click();
    }

    public void sortByHighToLow() {
        driver.findElement(sortButton).click();
        driver.findElement(sortingDescending).click();
    }

    // Alternative dropdown method
    public void sortByHighToLowUsingSelect() {
        Select dropdown = new Select(driver.findElement(selectLocator));
        dropdown.selectByValue("price-desc-rank");
    }

    public void moveSlider(int xOffset) {
        WebElement slider = driver.findElement(sliderLocator);
        Actions actions = new Actions(driver);
        actions.clickAndHold(slider).moveByOffset(xOffset, 0).release().perform();
    }

    public void addItemsLessThan15K() {
        int totalAdded = addItemsFromPage();

        if (totalAdded == 0) {
            try {
                driver.findElement(nextPage).click();
                totalAdded = addItemsFromPage();
            } catch (Exception e) {
                System.out.println("Next page not found or clickable.");
            }
        }

        System.out.println("Total products added to cart (price < 15k): " + totalAdded);
    }

    private int addItemsFromPage() {
        List<WebElement> prices = driver.findElements(priceLocator);
        int count = 0;

        for (int i = 0; i < prices.size(); i++) {
            String priceText = prices.get(i).getText().replaceAll("[^0-9]", "");
            if (!priceText.isEmpty()) {
                int price = Integer.parseInt(priceText);
                if (price < 15000) {
                    By cartButtonLocator = By.xpath(String.format(
                            "(//span[@data-component-id='2']//span[@class='a-price-whole'])[%d]/../../../../../../..//button",
                            i + 1));

                    List<WebElement> addToCartButtons = driver.findElements(cartButtonLocator);
                    if (!addToCartButtons.isEmpty()) {
                        addToCartButtons.get(0).click();
                        count++;
                    } else {
                        System.out.println("Item " + (i + 1) + " is out of stock or has no add-to-cart button.");
                    }
                }
            }
        }

        return count;
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }
}
