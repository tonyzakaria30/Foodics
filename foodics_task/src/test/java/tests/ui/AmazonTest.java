package tests.ui;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FreeShippingPage;
import pages.HomePage;
import pages.VideoGamesPage;

public class AmazonTest extends BaseTest {

    @Test
    public void testAmazonFlow() {
        // Step 1: Navigate through menu
        HomePage home = new HomePage(driver);
        home.clickAllMenu();
        home.seeAllBtnClick();
        home.videoGameBtnClick();
        home.allVideoGameBtnClick();

        // Step 2: Apply filters
        VideoGamesPage videoGames = new VideoGamesPage(driver);
        videoGames.setFreeShippingCheckBox();

        FreeShippingPage freeShippingPage = new FreeShippingPage(driver);
        freeShippingPage.applyNewItemFilter();
        freeShippingPage.sortByHighToLow();



        freeShippingPage.addItemsLessThan15K();


        int actualCount = freeShippingPage.getCartItemCount();
        Assert.assertEquals(actualCount, 5, "Cart items mismatch! Expected 5 items under 15k.");

        System.out.println("✅ Test completed: Navigated, filtered, and validated All Video Games.");
    }
}
