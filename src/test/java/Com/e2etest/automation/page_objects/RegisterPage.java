package Com.e2etest.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import Com.e2etest.automation.utils.ConfigFileReader;
import Com.e2etest.automation.utils.Setup;


public class RegisterPage {
	
	private static final WebElement  = null;

	private ConfigFileReader configFileReader;
	
	@FindBy(how = How.NAME, using = "firstName")
	public static WebElement firstName;

	@FindBy(how = How.NAME, using = "lastName")
	public static WebElement lastName;

	@FindBy(how = How.NAME, using = "phone")
	public static WebElement phone;

	@FindBy(how = How.ID, using = "userName")
	public static WebElement userName;

	@FindBy(how = How.ID, using = "address1")
	public static WebElement address1;

	@FindBy(how = How.ID, using = "city")
	public static WebElement city;

	@FindBy(how = How.ID, using = "state")
	public static WebElement state;

	@FindBy(how = How.ID, using = "postalCode")
	public static WebElement postalCode;

	@FindBy(how = How.ID, using = "country")
	public static WebElement country;

	@FindBy(how = How.ID, using = "email")
	public static WebElement email;

	@FindBy(how = How.NAME, using = "password")
	public static WebElement password;

	@FindBy(how = How.NAME, using = "confirmPassword")
	public static WebElement confirmPassword;

	@FindBy(how = How.TAG_NAME, using = "font")
	public static WebElement successMsg;
	
	public RegisterPage() {
	PageFactory.initElements(Setup.getDriver(), this);
	this.configFileReader =  new ConfigFileReader ();
	}
	
	//**create methods **/
	
		public void goToUrl() {
		
			Setup.getDriver().get(configFileReader.getProperties("home.url"));
		} 
		public void filUserName(String Username ){
			userName.sendKeys(Username);
			
		}
		public void fillpassword( String pswd) {
			password.sendKeys(pswd);
			
		}
		public void ClickonBtnSubmit() {
			btnsubmit.click();
			
	
 
	
		}	 
	 
}
	 
	 
	 