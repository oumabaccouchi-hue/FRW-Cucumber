package Com.e2etest.automation.step_definitions;

import Com.e2etest.automation.page_objects.AuthenticationPage;
import Com.e2etest.automation.page_objects.RegisterPage;
import io.cucumber.java.en.Given;

public class RegisterStepDefinition {
	
private RegisterPage registerPage;
public RegisterStepDefinition() {
	this.registerPage = new RegisterPage();	
}

	@Given("je me connecte sur l application Mercury")
	public void jeMeConnecteSurLApplicationMercury() {
		registerPage.goToUrl();
	  
	}
	
	
	
	}
	
	

