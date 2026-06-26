package hooks;

import BaseClass.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	BaseClass base = new BaseClass();
	 
    @Before
    public void setUp() {
        base.launchBrowser();
    }
 
    @After
    public void tearDown() {
        base.closeBrowser();
    }

}
