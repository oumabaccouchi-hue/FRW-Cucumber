package Com.e2etest.automation.step_definitions;


import Com.e2etest.automation.page_objects.AuthenticationPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert; 


public class AuthenticationStepDefinition {
	
	
	
	private AuthenticationPage authenticationPage;
	
	public AuthenticationStepDefinition() {
	this.authenticationPage = new AuthenticationPage();	
	}
	
	@Given("je me connecte sur l application Mercury")
	public void jeMeConnecteSurLApplicationMercury() {
		 authenticationPage.goToUrl();
	  
	}
	@When("je sasie leusername {string}")
	public void jeSasieLeusername(String name) {
		 authenticationPage.filUserName(name); 
	}
	@When("je saisie le password {string}")
	public void jeSaisieLePassword(String pswd) {
		authenticationPage.fillpassword(pswd);
	}
	@When("je clique sur le bouton Submit")
	public void jeCliqueSurLeBoutonSubmit() {
		authenticationPage.ClickonBtnSubmit();
	}
	@Then("je me redirige vers la page home {string}")
	public void jeMeRedirigeVersLaPageHome(String text){
	String message = AuthenticationPage.successMsg.getText();
	Assert.assertEquals(text, message);
	}



}
