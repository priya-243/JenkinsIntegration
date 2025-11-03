package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import base.BaseClass;
import io.cucumber.java.en.When;

public class WelcomePage extends BaseClass {
	

@When("Click on the CRMSFA link")
	public MyHomePage clikCrmsfa() {
	getDriver().findElement(By.linkText("CRM/SFA")).click();
        return new MyHomePage();
	}

}
