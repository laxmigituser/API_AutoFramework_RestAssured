package extent_report;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {
    private static ExtentReports extent;
    public static String reportDir;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    public static ExtentReports setupExtentReport() {
        Date date = new Date();
            String currentDate = new SimpleDateFormat("dd-MM-yyyy").format(date);
            String currentTime = new SimpleDateFormat("HH-mm-ss").format(date);
            reportDir = System.getProperty("user.dir")
                    + "/Reports/" + currentDate + "/" + currentTime;
            File dir = new File(reportDir);
            if(!dir.exists()){
                dir.mkdirs();
            }
            String reportFile = reportDir + "/index.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(reportFile);
            extent = new ExtentReports();
            extent.attachReporter(reporter);
            reporter.config().setReportName("API Automation Report");
            reporter.config().setDocumentTitle("Execution Results");
            reporter.config().setTheme(Theme.DARK);
            // Optional system info
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "YourName");
        return extent;
    }
}
