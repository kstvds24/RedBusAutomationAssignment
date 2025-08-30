package com.redBus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignment {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		WebDriver wd = new ChromeDriver(chromeOptions);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(15));
		wd.get("https://www.redbus.in/");

		By sourceButtonLocator = By
				.xpath("//div[contains(@class,'srcDestWrapper') and @role='button']//div[text()='From']");
		WebElement sourceButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
		sourceButtonElement.click();

		By searchSuggestionLocator = By.xpath("//div[contains(@class,'searchSuggestionWrapper')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionLocator));

		searchLocation(wd, wait, "Mumbai"); //From Location
		searchLocation(wd, wait, "Pune");   //To Location
		
		By searchButtonLocatore = By.xpath("//button[contains(@class,'primaryButton')]");
		wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocatore)).click();
		
		By primoButtonLocatore = By.xpath("//div[contains(text(),'Primo Bus')]");
		wait.until(ExpectedConditions.elementToBeClickable(primoButtonLocatore)).click();
		
		By subtitleLocator = By.xpath("//span[contains(@class,'subtitle')]");
		WebElement subtitleWebElement =wait.until(ExpectedConditions.visibilityOfElementLocated(subtitleLocator));
		wait.until(ExpectedConditions.textToBePresentInElement(subtitleWebElement, "buses"));
		System.out.println(subtitleWebElement.getText());
		
		By busesNameLocator = By.xpath("//div[contains(@class,'travelsName')]");
		
		JavascriptExecutor js = (JavascriptExecutor)wd;
		
	
		
		while(true) //Lazy Loading
		{
			List<WebElement> listOfBuses = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(busesNameLocator));
			List<WebElement> endOfList =   wd.findElements(By.xpath("//span[text()='End of list']"));
			if(!endOfList.isEmpty())
			{
				break;
			}
			js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth'});", listOfBuses.get(listOfBuses.size()-1));
		}
		List<WebElement> listOfBuses = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(busesNameLocator));
		listOfBuses.stream().map(x->x.getText()).forEach(System.out::println);
		System.out.println("No of Buses from Mumbai to Pune with Primo filter is:" + listOfBuses.size());
	}

	private static void searchLocation(WebDriver wd, WebDriverWait wait, String location) {
		WebElement fromTxtBoxElement = wd.switchTo().activeElement();
		fromTxtBoxElement.sendKeys(location);

		By searchCategoryLocator = By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement> searchCategoryElements = wait
				.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator, 2));

		WebElement locationSearchResult = searchCategoryElements.get(0);
		
		
		// Chaining of WebElements
		By locationNameLocator = By.xpath(".//div[contains(@class,'listItem')]");
		List<WebElement> locationListElements = locationSearchResult.findElements(locationNameLocator);
		for (WebElement locations : locationListElements) {
			System.out.println(locations.getText());
			if (locations.getText().equals(location)) {
				locations.click();
				break;
			}
		}
	}

}
