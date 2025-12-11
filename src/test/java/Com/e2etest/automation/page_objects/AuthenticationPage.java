package Com.e2etest.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import Com.e2etest.automation.utils.ConfigFileReader;
import Com.e2etest.automation.utils.Setup;

public class AuthenticationPage {

	private ConfigFileReader configFileReader;
/**@FindBy**/
	
	@FindBy(how = How.NAME ,using = "userName")
	public static WebElement userName;
	

	@FindBy(how = How.NAME ,using = "password")
	public static WebElement password;
	

	@FindBy(how = How.NAME ,using = "submit")
	public static WebElement btnSubmit;
   
	@FindBy(how = How.TAG_NAME ,using = "h3")
	public static WebElement successMsg;

	
	public AuthenticationPage () {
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
	public void ClickonBtnSubmit( ) {
		btnSubmit.click();
		
}

	
	
	
	
	
}
	
	
	