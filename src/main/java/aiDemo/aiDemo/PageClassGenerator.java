package aiDemo.aiDemo;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class PageClassGenerator {

    public static void generatePageClass(WebDriver driver, List<WebElement> elements) {

        String pageTitle = driver.getTitle();
        String className = pageTitle.replaceAll("[^a-zA-Z0-9]", "") + "Page";

        StringBuilder classContent = new StringBuilder();

        classContent.append("import org.openqa.selenium.*;\n\n");
        classContent.append("public class ").append(className).append(" {\n\n");

        classContent.append("WebDriver driver;\n\n");

        classContent.append("public ").append(className).append("(WebDriver driver){\n");
        classContent.append("this.driver = driver;\n");
        classContent.append("}\n\n");

        Set<String> locatorNames = new HashSet<>();

        for (WebElement element : elements) {

            String locator = LocatorGenerator.generateLocator(element);

            String locatorName = generateLocatorName(element);

            // ensure unique locator names
            System.out.println("Generated locator name: " + locatorName);
            int counter = 1;
            String uniqueName = locatorName;

            while(locatorNames.contains(uniqueName)){
                uniqueName = locatorName + counter;
                counter++;
            }

            locatorNames.add(uniqueName);

            classContent.append("By ").append(uniqueName)
                    .append(" = ").append(locator).append(";\n");

            // Generate actions
            classContent.append(generateActions(uniqueName));
        }

        classContent.append("}");

        saveJavaFile(className, classContent.toString());
    }


    // Generate readable locator name
    private static String generateLocatorName(WebElement element){

        String id = element.getAttribute("id");
        String name = element.getAttribute("name");
        String text = element.getText();
        String tag = element.getTagName();

        if(id != null && !id.isEmpty())
            return id.replaceAll("[^a-zA-Z0-9]", "");

        if(name != null && !name.isEmpty())
            return name.replaceAll("[^a-zA-Z0-9]", "");

        if(text != null && !text.isEmpty())
            return text.replaceAll("[^a-zA-Z0-9]", "");

        return tag + "Element";
    }


    // Auto generate actions
    private static String generateActions(String locatorName){

        String methodName = capitalize(locatorName);

        return "\npublic void click" + methodName + "() {\n" +
                "driver.findElement(" + locatorName + ").click();\n" +
                "}\n\n" +

                "public void type" + methodName + "(String text) {\n" +
                "driver.findElement(" + locatorName + ").sendKeys(text);\n" +
                "}\n\n";
    }


    private static String capitalize(String name){
        return name.substring(0,1).toUpperCase() + name.substring(1);
    }


    // Save Java file
    private static void saveJavaFile(String className, String content){

        try {

            String folderPath = "src/test/java/generatedPages/";
            java.io.File folder = new java.io.File(folderPath);

            if(!folder.exists()){
                folder.mkdirs();
            }

            FileWriter writer = new FileWriter(folderPath + className + ".java");

            writer.write(content);
            writer.close();

            System.out.println("Page class generated successfully: " + className);

        } catch(IOException e){
            e.printStackTrace();
        }
    }
}