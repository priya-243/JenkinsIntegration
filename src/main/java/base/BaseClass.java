package base;

import java.io.IOException;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import utils.ReadExcel;

public class BaseClass extends AbstractTestNGCucumberTests{

	private static final ThreadLocal<EdgeDriver> driver=new ThreadLocal<EdgeDriver>();
	public String filename;
	
	public void setDriver()
	{
		driver.set(new EdgeDriver());
	}
	
	public EdgeDriver getDriver()
	{
	EdgeDriver edgeDriver = driver.get();
	return edgeDriver;
	}



	@BeforeMethod
	public void preConditions() {
		System.setProperty("webdriver.edge.driver", "C:\\Project\\JulyWeekDay\\driver\\msedgedriver.exe");
		//driver = new EdgeDriver();
		setDriver();
		
		getDriver().get("http://leaftaps.com/opentaps");
		getDriver().manage().window().maximize();

	}

	@AfterMethod
	public void postConditions() {
		getDriver().close();

	}
	@DataProvider(name="fetchdata")
	public String[][] setData() throws IOException {
		String[][] readData = ReadExcel.readData(filename);
        return readData;
	}

}
