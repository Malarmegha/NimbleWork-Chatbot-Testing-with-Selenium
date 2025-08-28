import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class NimbleWorkBotAutomation {
	    public static void main(String[] args) throws InterruptedException {
	        // Set up ChromeDriver
	    	//System.setProperty("webdriver.gecko.driver","./software/gecko.exe");
	    	System.setProperty("webdriver.gecko.driver", "./software/geckodriver.exe");
	        WebDriver driver = new FirefoxDriver();
	        
	        driver.manage().window().maximize();
	        driver.get("https://www.nimblework.com/");

	        // Explicit wait
	       WebDriverWait wait = new WebDriverWait(driver,20);
	        try {
	            // Wait for bot icon and click
	            WebElement botIcon = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("img[alt='Bot'], button.chat-bot-icon, div#botIcon")));
	            botIcon.click();
	            
	            // Explicit wait
	 	       WebDriverWait wait1 = new WebDriverWait(driver,20);

	            // Wait for chat input
	            WebElement chatInput = wait1.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.cssSelector("input[type='text'], textarea")));
	            chatInput.sendKeys("hi");
	            chatInput.submit();
	            
	            // Explicit wait
	 	       WebDriverWait wait2 = new WebDriverWait(driver,20);

	            // Wait for bot response
	            WebElement botResponse = wait2.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.cssSelector("div.bot-response, div.message, .chat-msg")));
	            String actualResponse = botResponse.getText().trim();
	            String expectedResponse = "Hello there!\n" +
	                    "Welcome to the NimbleWork.com! I'm your digital companion, here to make " +
	                    "your experience a breeze. Whether it's any info you need or just a friendly chat, I'm at your " +
	                    "service. Let's dive in and make things happen! How can I assist you today?";

	            // Validation
	            if (actualResponse.equals(expectedResponse)) {
	                System.out.println("✅ Test Passed: Bot response is correct!");
	            } else {
	                System.out.println("❌ Test Failed!");
	                System.out.println("Expected:\n" + expectedResponse);
	                System.out.println("Actual:\n" + actualResponse);
	            }

	        } catch (Exception e) {
	            System.out.println("❌ Exception occurred: " + e.getMessage());
	        } finally {
	            // Close browser
	            driver.quit();
	        }
	    }
	}
