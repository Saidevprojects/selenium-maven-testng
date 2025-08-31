import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserLaunch {
    public static void main(String[] args) {
        // Set the path to your EdgeDriver executable
        System.setProperty("webdriver.edge.driver", "C:\\Users\\SAI KRISH\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        
        // Create a new instance of EdgeDriver
        WebDriver driver = new EdgeDriver();
        
        // Open Google homepage
        driver.get("https://www.google.com");
        
        // Print the page title
        System.out.println("Page title is: " + driver.getTitle());
        
       
    }
}
