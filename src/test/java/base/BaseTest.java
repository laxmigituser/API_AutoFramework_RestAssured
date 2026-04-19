package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import extent_report.ExtentManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utils.RequestCleanUp;
import wiremock.MockServer;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;

import java.lang.reflect.Method;

public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void setup() {
        MockServer.start();
        RestAssured.defaultParser = Parser.JSON;
    }

    @BeforeMethod
    public void before(Method method) {

    }

    @AfterMethod
    public void after() {
        RequestCleanUp.clean();
    }

    @AfterSuite
    public void tearDown() {
        MockServer.stop();
    }

}
