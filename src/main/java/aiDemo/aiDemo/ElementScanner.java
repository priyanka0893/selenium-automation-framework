package aiDemo.aiDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementScanner {
	

    public static List<WebElement> scanElements(WebDriver driver){

        return driver.findElements(By.xpath("//input | //button | //a | //select | //textarea"));

    }
    
    public static String getPageName(WebDriver driver){

        String title = driver.getTitle();

        title = title.replaceAll("[^a-zA-Z0-9 ]", "");
        String[] words = title.split(" ");
        StringBuilder pageName = new StringBuilder();
        for(String word : words){
            if(!word.isEmpty()){
                pageName.append(
                    word.substring(0,1).toUpperCase() +
                    word.substring(1).toLowerCase()
                );
            }
        }

        pageName.append("Page");

        return pageName.toString();
    }
}