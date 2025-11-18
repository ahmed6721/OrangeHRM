package StepDefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepdef {

	WebDriver driver;
	@Given("Open any browser")
	public void open_any_browser() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	}

	@Given("Go to application with link")
	public void go_to_application_with_link() throws InterruptedException {
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    Thread.sleep(2000);
	}

	@When("put valid user")
	public void put_valid_user() throws InterruptedException {
	    driver.findElement(By.xpath("//*[@placeholder='Username']")).sendKeys("Admin");
	    Thread.sleep(2000);
	}

	@When("put empty password")
	public void put_empty_password() throws InterruptedException {
		driver.findElement(By.xpath("//*[@placeholder='Password']")).sendKeys("");
		Thread.sleep(2000);
	}

	@When("click login button")
	public void click_login_button() throws InterruptedException {
		driver.findElement(By.xpath("//*[@type='submit']")).click();
		Thread.sleep(2000);
	}

	@Then("login should failed & no logout button")
	public void login_should_failed_no_logout_button() {
		try {
			Boolean stastus = driver.findElement(By.xpath("//*[text()='Dashboard']")).isDisplayed();
			System.out.println("Dashbord button is not visible :"+stastus);
		} catch (Exception e) {}
		driver.quit();
	}
	
	@When("put valid password")
	public void put_valid_password() throws InterruptedException {
		driver.findElement(By.xpath("//*[@placeholder='Password']")).sendKeys("admin123");
		Thread.sleep(2000);
	}

	@Then("login should pass & logout button should there")
	public void login_should_pass_logout_button_should_there() {
		Boolean stastus = driver.findElement(By.xpath("//*[text()='Dashboard']")).isDisplayed();
		System.out.println("DashbORD out button is visible :"+stastus);
		driver.quit();
	}

	@When("put invalid user")
	public void put_invalid_user() throws InterruptedException {
		driver.findElement(By.xpath("//*[@placeholder='Username']")).sendKeys("Admin1");
		Thread.sleep(2000);
	}

	@When("put invalid password")
	public void put_invalid_password() throws InterruptedException {
		driver.findElement(By.xpath("//*[@placeholder='Password']")).sendKeys("admin12345"); 
		Thread.sleep(2000);
	}

	@When("put empty user")
	public void put_empty_user() throws InterruptedException {
		driver.findElement(By.xpath("//*[@placeholder='Username']")).sendKeys("");
		Thread.sleep(2000);
	}




}
