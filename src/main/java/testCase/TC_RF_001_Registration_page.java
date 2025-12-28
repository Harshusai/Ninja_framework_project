package testCase;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import baseTest.baseclass_ninja;
import pageTest.Registration_page;

public class TC_RF_001_Registration_page extends baseclass_ninja {


    @Test
    public void verifyRegistration() {

        Registration_page rp =
                new Registration_page(driver);

        rp.register();
    }

	
      
    
}
