package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import javax.swing.plaf.synth.SynthOptionPaneUI;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;  //log4j2
import org.apache.logging.log4j.Logger;   //log4j2
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {

    public static WebDriver driver;  
    public Properties pt;  //properties
    public Logger logger;  //log4j2

    @Parameters({"os","browser"})
    @BeforeClass(groups={"sanity","regression","master"})
 
    	public void setup(@Optional("windows") String os,@Optional("chrome") String br) throws IOException {
    		System.out.println("before starting the class");
        FileReader pt_file = new FileReader(".//src//test//resources//config.properties"); //loading for properties
        pt= new Properties();   //object for properties
        pt.load(pt_file);     //load the properties files
        System.out.println("after pt");        //for debug

        logger=LogManager.getLogger(this.getClass());
        System.out.println("after logger");

        if(pt.getProperty("execution").equals("remote")) {
            DesiredCapabilities cap = new DesiredCapabilities();

            if(os.equalsIgnoreCase("windows")) {
                cap.setPlatform(Platform.WIN11);
            } else if(os.equalsIgnoreCase("mac")) {
                cap.setPlatform(Platform.MAC);
            } else if(os.equalsIgnoreCase("linux")) {
                cap.setPlatform(Platform.LINUX);
            } else {
                System.out.println("no matching os");
                return;
            }

            switch(br.toLowerCase()) {
                case "chrome": cap.setBrowserName("chrome");break;
                case "edge": cap.setBrowserName("MicrosoftEgde"); break;
                case "firefox" :cap.setBrowserName("firefox");break;
                case "safari" : cap.setBrowserName("safari"); break;
                default: System.out.println("no matching browser"); return;
            }

            driver = new RemoteWebDriver(new URL(pt.getProperty("gridURL")), cap);
        }
        System.out.println("before lauch the browser");
        if(pt.getProperty("execution").equals("local")) {
            switch(br.toLowerCase()) {
                case "chrome": driver = new ChromeDriver(); break;
                case "edge": driver = new EdgeDriver(); break;
                case"firefox": driver = new FirefoxDriver(); break;
                default:System.out.println("invalid browser"); return;
            }
        }
        System.out.println("after launching the browser");
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(pt.getProperty("appURL"));
    }

    @AfterClass(groups={"sanity","regression","master"})
    public void teardown() throws InterruptedException {
        driver.quit();
    }

    public String randomString() {
        return RandomStringUtils.randomAlphabetic(10);
    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomPassword() {
        String randomStrings = RandomStringUtils.randomAlphabetic(10);
        String randomnumbers =RandomStringUtils.randomNumeric(10);
        return (randomStrings+"#"+randomnumbers);
    }

    public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+ tname + "_"+ timeStamp + ".png";
        File targetFile = new File(targetFilePath);
        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }
}

