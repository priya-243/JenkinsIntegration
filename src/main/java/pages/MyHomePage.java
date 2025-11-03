package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import base.BaseClass;
import io.cucumber.java.en.And;

public class MyHomePage extends BaseClass {
	

@And("Clcik on the Leads Link")
public MyLeadsPage clickLeadsLink() {
		
	getDriver().findElement(By.linkText("Leads")).click();
	return new MyLeadsPage();
	}


}
