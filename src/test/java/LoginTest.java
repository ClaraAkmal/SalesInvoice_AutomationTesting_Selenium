import net.bytebuddy.build.Plugin;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{
    LoginPage login;
    @Test(priority = 0 ,groups = {"LoginTestgroup"})
    public void openBrowser(){
        login = new LoginPage(driver);
    }
    @Test(priority = 1 ,groups = {"LoginTestgroup"})
    public void login(){
        login.setUserName("clara.pharma");
        login.setPassword("Clara@12345");
        login.clickLogin();
    }
    @Test(priority = 2 ,groups = {"LoginTestgroup"})
    public void assertLogin(){
        String expected="هاكاثون";
        String actual= login.getAppLogo();
        Assert.assertEquals(actual, expected, "app logo text did not match!");

    }


}
