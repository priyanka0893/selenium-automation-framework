package aiDemo.aiDemo;

public class GenerateActionMethod {

    public static String generateActionMethod(String elementName, String tag) {
        String tagLower = tag == null ? "" : tag.toLowerCase();
        String cap = capitalize(elementName);

        switch (tagLower) {
            case "input":
            case "textarea":
                return generateTextInputMethods(elementName, cap);
            case "button":
                return generateClickMethod(elementName, cap);
            case "a":
                return generateLinkMethods(elementName, cap);
            case "select":
                return generateSelectMethods(elementName, cap);
            case "checkbox":
            case "input:checkbox":
            case "radio":
            case "input:radio":
                return generateToggleMethods(elementName, cap);
            case "img":
                return generateImageMethods(elementName, cap);
            default:
                return generateGenericMethods(elementName, cap);
        }
    }

    private static String generateTextInputMethods(String byName, String cap) {
        return ""
            + "public void setText" + cap + "(String value) {\n"
            + "    WebElement el = driver.findElement(" + byName + ");\n"
            + "    el.clear();\n"
            + "    el.sendKeys(value);\n"
            + "}\n\n"
            + "public String getText" + cap + "() {\n"
            + "    return driver.findElement(" + byName + ").getAttribute(\"value\");\n"
            + "}";
    }

    private static String generateClickMethod(String byName, String cap) {
        return ""
            + "public void click" + cap + "() {\n"
            + "    driver.findElement(" + byName + ").click();\n"
            + "}";
    }

    private static String generateLinkMethods(String byName, String cap) {
        return ""
            + "public void click" + cap + "() {\n"
            + "    driver.findElement(" + byName + ").click();\n"
            + "}\n\n"
            + "public String getLinkText" + cap + "() {\n"
            + "    return driver.findElement(" + byName + ").getText();\n"
            + "}";
    }

    private static String generateSelectMethods(String byName, String cap) {
        return ""
            + "public void select" + cap + "ByVisibleText(String text) {\n"
            + "    new org.openqa.selenium.support.ui.Select(driver.findElement(" + byName + ")).selectByVisibleText(text);\n"
            + "}\n\n"
            + "public void select" + cap + "ByValue(String value) {\n"
            + "    new org.openqa.selenium.support.ui.Select(driver.findElement(" + byName + ")).selectByValue(value);\n"
            + "}\n\n"
            + "public String getSelected" + cap + "() {\n"
            + "    return new org.openqa.selenium.support.ui.Select(driver.findElement(" + byName + ")).getFirstSelectedOption().getText();\n"
            + "}";
    }

    private static String generateToggleMethods(String byName, String cap) {
        return ""
            + "public void check" + cap + "() {\n"
            + "    WebElement el = driver.findElement(" + byName + ");\n"
            + "    if (!el.isSelected()) el.click();\n"
            + "}\n\n"
            + "public void uncheck" + cap + "() {\n"
            + "    WebElement el = driver.findElement(" + byName + ");\n"
            + "    if (el.isSelected()) el.click();\n"
            + "}\n\n"
            + "public boolean is" + cap + "Selected() {\n"
            + "    return driver.findElement(" + byName + ").isSelected();\n"
            + "}";
    }

    private static String generateImageMethods(String byName, String cap) {
        return ""
            + "public void click" + cap + "() {\n"
            + "    driver.findElement(" + byName + ").click();\n"
            + "}\n\n"
            + "public String getAlt" + cap + "() {\n"
            + "    return driver.findElement(" + byName + ").getAttribute(\"alt\");\n"
            + "}";
    }

    private static String generateGenericMethods(String byName, String cap) {
        return ""
            + "public void click" + cap + "() {\n"
            + "    driver.findElement(" + byName + ").click();\n"
            + "}\n\n"
            + "public String getText" + cap + "() {\n"
            + "    return driver.findElement(" + byName + ").getText();\n"
            + "}";
    }

    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        if (s.length() == 1) return s.toUpperCase();
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
