package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.AmazonHomePage;
import pages.AmazonSearchResultsPage;
import utils.CSVReaderUtil;
import utils.CSVWriterUtil;

import java.util.List;

public class AmazonSearchTest extends BaseTest {

    @Test
    public void searchSportsProducts() {
        List<String> products = CSVReaderUtil.readCSV("src/test/resources/testdata/products.csv");

        for (String product : products) {
            driver.get("https://www.amazon.in");
            AmazonHomePage homePage = new AmazonHomePage(driver);
            homePage.searchProduct(product);

            AmazonSearchResultsPage resultsPage = new AmazonSearchResultsPage(driver);
            String name = resultsPage.getProductName();
            String price = resultsPage.getPrice();
            String rating = resultsPage.getRating();
            String reviews = resultsPage.getReviews();

            // Debugging output
            System.out.println("Product: " + name +
                    " | Price: " + price +
                    " | Rating: " + rating +
                    " | Reviews: " + reviews);

            CSVWriterUtil.writeCSV("reports/results.csv", name, price, rating, reviews);
        }
    }
}