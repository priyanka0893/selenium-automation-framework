package aiDemo.aiDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverManager {
		private static DriverManager instance;
		WebDriver driver = new ChromeDriver();

	private DriverManager() {
		// Private constructor to prevent instantiation
	}

	public static DriverManager getInstance() {
		if (instance == null) {
			instance = new DriverManager();
		}
		return instance;
	}

	public void quitDriver() {
		driver.quit();
		System.out.println("Driver quit.");
	}

}
