package aiDemo.aiDemo;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainAgent {

    public static void main(String[] args) throws Exception{

        WebDriver driver = DriverManager.getInstance().driver;

        driver.get("https://practicetestautomation.com/");
        driver.manage().window().maximize();

        List<WebElement> elements =
         ElementScanner.scanElements(driver);

       PageClassGenerator.generatePageClass(driver,elements);
        
        /*System.out.println("AI Analysis of elements with methods to interact with them:");
        List<WebElement> elementsnew =
        		driver.findElements(By.xpath("//input | //button"));

        		for(WebElement element : elementsnew){

        		    String html = element.getAttribute("outerHTML");

        		    String aiResponse = OpenAIClient.askGPT(html);

        		    System.out.println(aiResponse);
        		}*/
        driver.quit();

    }
}