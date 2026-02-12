package test2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.concurrent.TimeUnit;

public class stepdefinition { 
    WebDriver driver = new ChromeDriver();

    @SuppressWarnings("deprecation")
	@Given("I am on the Times of India homepage")
    public void i_am_on_the_times_of_india_homepage() {
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 
        	driver.get("https://timesofindia.indiatimes.com");
        		driver.manage().window().maximize();
    }

    @When("I select Hindi from the language dropdown")
    public void i_select_hindi_from_the_language_dropdown() {
        WebElement dropdown = driver.findElement(By.xpath("//div[@class='lang_selector']//span"));
        	dropdown.click();

        WebElement hindiOption = driver.findElement(By.xpath("//li[@data-lid='hin']"));
        	hindiOption.click();
    }

    @Then("I should see the page in Hindi")
    public void i_should_see_the_page_in_hindi() {
        WebElement element = driver.findElement(By.xpath("//h1[contains(text(),'हिन्दी')]"));
        	System.out.println("Hindi page loaded: " + element.getText()); 
        		driver.quit();
    }
}
