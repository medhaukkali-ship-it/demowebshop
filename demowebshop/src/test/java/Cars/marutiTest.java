package Cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class marutiTest {
	
@Test
public void launch() {
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.marutisuzuki.com/arena");
	Reporter.log("Maruti launched", true);
}
}
