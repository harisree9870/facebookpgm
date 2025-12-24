	package FBpagepkg;
	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	
	public class FBpageclass {
		
		WebDriver driver;
		
		@FindBy(xpath = "//*[@id=\"email\"]")
		WebElement emailid;
		
		@FindBy(xpath = "//*[@id=\"pass\"]")
		WebElement passd;
		
		@FindBy(name="login")
		WebElement login;
		
		public FBpageclass(WebDriver driver)
		{
			this.driver = driver; 
			PageFactory.initElements(driver, this);
			
		}
		
		public void loginpage(String email,String password)
		{
			emailid.clear();
			passd.clear();
			emailid.sendKeys(email);
			passd.sendKeys(password);
		}
		
		public void loginclick()
		{
			login.click();
		}
		
		
	
	}
