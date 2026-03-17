package aiDemo.aiDemo;

import org.openqa.selenium.WebElement;

import java.util.HashSet;
import java.util.Set;

public class LocatorGenerator {

    private static Set<String> usedNames = new HashSet<>();

    public static String generateLocator(WebElement element) {

        String id = safeTrim(element.getAttribute("id"));
        String name = safeTrim(element.getAttribute("name"));
        String tag = safeTrim(element.getTagName());
        String text = safeTrim(element.getText());

        if (id != null && !id.isEmpty()) {
            return "By.id(\"" + escapeForJava(id) + "\")";
        }

        if (name != null && !name.isEmpty()) {
            return "By.name(\"" + escapeForJava(name) + "\")";
        }

        if ("a".equalsIgnoreCase(tag) && text != null && !text.isEmpty()) {
            return "By.linkText(\"" + escapeForJava(text) + "\")";
        }

        return "By.xpath(\"//" + escapeForJava(tag != null ? tag : "") + "\")";
    }

    // ⭐ NEW METHOD → Generate unique element name
    public static String generateElementName(WebElement element){

        String id = safeTrim(element.getAttribute("id"));
        String nameAttr = safeTrim(element.getAttribute("name"));
        String placeholder = safeTrim(element.getAttribute("placeholder"));
        String text = safeTrim(element.getText());
        String tag = safeTrim(element.getTagName());

        String baseName = "";

        if(id != null && !id.isEmpty()){
            baseName = id;
        } else if(nameAttr != null && !nameAttr.isEmpty()){
            baseName = nameAttr;
        } else if(placeholder != null && !placeholder.isEmpty()){
            baseName = placeholder;
        } else if(text != null && !text.isEmpty()){
            baseName = text;
        } else {
            baseName = tag;
        }

        baseName = cleanName(baseName);
        baseName = addSuffix(baseName, tag);
        baseName = makeUnique(baseName);

        return baseName;
    }

    private static String cleanName(String text){

        text = text.replaceAll("[^a-zA-Z0-9 ]", "");

        String[] words = text.split(" ");
        StringBuilder result = new StringBuilder();

        for(int i=0; i<words.length; i++){

            if(words[i].isEmpty()) continue;

            if(i == 0){
                result.append(words[i].toLowerCase());
            } else {
                result.append(
                    words[i].substring(0,1).toUpperCase() +
                    words[i].substring(1).toLowerCase()
                );
            }
        }

        return result.toString();
    }

    private static String addSuffix(String name, String tag){

        if(tag == null) return name;

        switch(tag.toLowerCase()){
            case "input": return name + "Input";
            case "button": return name + "Button";
            case "a": return name + "Link";
            case "select": return name + "Dropdown";
            case "textarea": return name + "TextArea";
            default: return name;
        }
    }

    private static String makeUnique(String name){

        String unique = name;
        int counter = 1;

        while(usedNames.contains(unique)){
            unique = name + counter;
            counter++;
        }

        usedNames.add(unique);
        return unique;
    }

    private static String safeTrim(String s) {
        return s == null ? null : s.trim();
    }

    private static String escapeForJava(String s) {
        return s == null ? "" : s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}