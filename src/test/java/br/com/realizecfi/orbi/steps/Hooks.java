package br.com.realizecfi.orbi.steps;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.ProjectSettings;
import br.com.realizecfi.orbi.base.util.FileUtil;
import br.com.realizecfi.orbi.base.util.PropertiesUtil;
import io.appium.java_client.remote.MobileCapabilityType;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collection;

public class Hooks {
    private static final String URL_APPIUM = "http://localhost:4723/wd/hub";
    private static final String URL_BROWSERSTACK = "http://hub.browserstack.com/wd/hub";
    private static final String ANDROID = "android";
    private static final String SPACE = " ";
    private static final String IOS = "ios";
    private static final String BROWSERSTACK_USERNAME = "BROWSERSTACK_USERNAME";
    private static final String BROWSERSTACK_ACCESS_KEY = "BROWSERSTACK_ACCESS_KEY";
    private static final String DEVICE = "device";
    private static final String APP_PACKAGE = "appPackage";
    private static final String BROWSERSTACK_APPIUM_VERSION = "browserstack.appium_version";
    private static final String DEVICE_NAME = "device.name";
    private static final String DEVICE_VERSION = "device.version";
    private static final String AUTO_ACCEPT_ALERTS = "autoAcceptAlerts";
    private static final String AUTOMATION_NAME = "automationName";
    private static final String PROJECT_NAME = "project.name";
    private static final String PROJECT_BUILD = "project.build";
    private static final String BUILD = "build";
    private static final String UNICODE_KEYBOARD = "unicodeKeyboard";
    private static final String RESET_KEYBOARD = "resetKeyboard";
    private static final String PLATFORM_NAME = "platformName";
    private static final String LAB_EXECUTION = "labExecution";
    private static final String APP_ACTIVITY = "appActivity";
    PropertiesUtil propertiesUtil;
    String platformName;
    String environment;

    @Before
    public void initAndroid(Scenario scenario) {
        AppiumDriverManager.shared().setEnvironment(System.getenv("profile"), scenario);
        propertiesUtil = new PropertiesUtil();
        setProjectName(scenario);
        platformName = System.getProperty(PLATFORM_NAME).toLowerCase();
        getIdDevice(scenario.getSourceTagNames());
        buildDriver(scenario);
    }

    @After
    public void endTest() {
        AppiumDriverManager.shared().setTestData(null);
        AppiumDriverManager.shared().teardownDriver();
    }

    public void buildDriver(Scenario scenario) {
        switch (System.getProperty(LAB_EXECUTION)) {
            case "localIos":
                try {
                    buildAppiumDriver(prepareiOS(), new URL(URL_APPIUM));
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }

                break;
            case "localAndroid":
                try {
                    buildAppiumDriver(prepareAndroid(), new URL(URL_APPIUM));
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }

                break;
            case "mobileAppBrowserstack":
                try {
                    setCapabilities();
                    buildBrowserStackDriver();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            default:
                throw new IllegalStateException("Unexpected value: " + System.getProperty(LAB_EXECUTION));
        }
    }

    public void buildAppiumDriver(DesiredCapabilities capabilities, URL uri) {
        AppiumDriverManager.shared().setDriverConfiguration(capabilities, uri);
        AppiumDriverManager.shared().getDriver();
    }

    public void buildBrowserStackDriver() {
        String app = null;

        // String platformName = System.getProperty(PLATFORM_NAME).toLowerCase();
        DesiredCapabilities capabilities = new DesiredCapabilities();

        switch (platformName) {
            case IOS:
                app = propertiesUtil.getPropertyByName("browserstack.capabilities.ios.app_url");
                capabilities.setCapability(
                        BUILD, propertiesUtil.getPropertyByName("browserstack.capabilities.build.ios"));
                capabilities.setCapability(
                        MobileCapabilityType.AUTOMATION_NAME, System.getProperty(AUTOMATION_NAME));
                capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, platformName);
                capabilities.setCapability(AUTO_ACCEPT_ALERTS, true);
                break;
            case ANDROID:
                app = propertiesUtil.getPropertyByName("browserstack.capabilities.android.app_url");
                capabilities.setCapability(BUILD,
                        propertiesUtil.getPropertyByName("browserstack.capabilities.build.android"));
                capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, System.getProperty(AUTOMATION_NAME));
                capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, platformName);
                capabilities.setCapability(UNICODE_KEYBOARD, true);
                capabilities.setCapability(RESET_KEYBOARD, true);
                break;
            default:
                throw new WebDriverException(String.format("O 'platformName' e a variável de ambiente do aplicativo devem "
                        + "ser definidas\n PlatformName: %s\n App: %s", platformName, app));
        }

        if (app != null) {
            capabilities.setCapability("app", app);
            try {
                buildAppiumDriver(addDefaultCapsBrowserStack(capabilities), new URL(URL_BROWSERSTACK));
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
    }

    public DesiredCapabilities prepareiOS() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, IOS);
        capabilities.setCapability(MobileCapabilityType.PLATFORM_VERSION, System.getProperty(DEVICE_VERSION));
        capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, System.getProperty(DEVICE_NAME));
        capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "XCUITest");
        capabilities.setCapability(MobileCapabilityType.APP, System.getProperty("bundleId"));

        return addDefaultCaps(capabilities);
    }

    public DesiredCapabilities prepareAndroid() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, System.getProperty(PLATFORM_NAME));
        //capabilities.setCapability(MobileCapabilityType.PLATFORM_VERSION, System.getProperty("device.version"));
        capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, System.getProperty(DEVICE_NAME));
        capabilities.setCapability(APP_PACKAGE, System.getProperty(APP_PACKAGE));
        capabilities.setCapability(APP_ACTIVITY, System.getProperty(APP_ACTIVITY));

        return addDefaultCaps(capabilities);
    }

    public DesiredCapabilities addDefaultCaps(DesiredCapabilities caps) {
        caps.setCapability("connectHardwareKeyboard", true);
        caps.setCapability(UNICODE_KEYBOARD, true);
        caps.setCapability(RESET_KEYBOARD, true);
        caps.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
        caps.setCapability(AUTO_ACCEPT_ALERTS, true);
        caps.setCapability("autoGrantPermissions", true);

        return caps;
    }

    public DesiredCapabilities addDefaultCapsBrowserStack(DesiredCapabilities capabilities) {
        setCredentials();
        capabilities.setCapability("browserstack.user", System.getenv(BROWSERSTACK_USERNAME));
        capabilities.setCapability("browserstack.key", System.getenv(BROWSERSTACK_ACCESS_KEY));
        capabilities.setCapability(DEVICE, System.getProperty(DEVICE_NAME));
        capabilities.setCapability("os_version", System.getProperty(DEVICE_VERSION));
        capabilities.setCapability(
                "browserstack.networkLogs",
                propertiesUtil.getPropertyByName("browserstack.capabilities.networkLogs"));
        capabilities.setCapability(
                BROWSERSTACK_APPIUM_VERSION, System.getenv(BROWSERSTACK_APPIUM_VERSION));
        capabilities.setCapability(
                "project", propertiesUtil.getPropertyByName("browserstack.capabilities.project"));
        capabilities.setCapability("name", System.getProperty(PROJECT_NAME));
        capabilities.setCapability(
                "browserstack.debug", propertiesUtil.getPropertyByName("browserstack.capabilities.debug"));
        //capabilities.setCapability("browserstack.local", propertiesUtil.getPropertyByName("browserstack.capabilities.local"));
        capabilities.setCapability(
                "browserstack.video", propertiesUtil.getPropertyByName("browserstack.capabilities.video"));
        capabilities.setCapability(
                PROJECT_BUILD, System.getProperty(PROJECT_BUILD));

        return capabilities;
    }

    public void setCredentials() {
        if (AppiumDriverManager.shared().getProfile().equals("default")) {
            System.setProperty(BROWSERSTACK_ACCESS_KEY, propertiesUtil.getPropertyByName("browserstack.username"));
            System.setProperty(BROWSERSTACK_USERNAME, propertiesUtil.getPropertyByName("browserstack.access_key"));
        }
    }

    public void setProjectName(Scenario scenario) {
        String testCaseKey = getTestCaseKey(scenario);
        String name = "";

        if (testCaseKey != null) {
            name = testCaseKey.toUpperCase();
        }

        name = name + SPACE + scenario.getName();
        System.setProperty(PROJECT_NAME, name);
    }

    public String getTestCaseKey(Scenario scenario) {
        String test = scenario.getSourceTagNames().stream().filter(
            e -> e.contains("TestCaseKey")).findFirst().orElse(" = ").split("=")[1];

        if (!test.equals(SPACE)) {
            return test;
        }

        return null;
    }

    public void setCapabilities() throws IOException {
        String devices = new FileUtil().generateStringFromResource(ProjectSettings.DEVICE_PATH);
        JSONArray devicesArray;
        JSONObject jsonPlatform = new JSONObject(devices);

        switch (platformName) {
            case ANDROID:
                devicesArray = jsonPlatform.getJSONArray(ANDROID);

                for (Object cap : devicesArray) {
                    JSONObject capabilities = new JSONObject(cap.toString());

                    if (environment.contains(capabilities.get(DEVICE).toString())) {
                        System.setProperty(DEVICE_NAME, capabilities.get(DEVICE_NAME).toString());
                        System.setProperty(DEVICE_VERSION, capabilities.get(DEVICE_VERSION).toString());
                        System.setProperty(AUTOMATION_NAME, capabilities.get(AUTOMATION_NAME).toString());
                    }
                }

                break;

            case IOS:
                devicesArray = jsonPlatform.getJSONArray(IOS);

                for (Object cap : devicesArray) {
                    JSONObject capabilities = new JSONObject(cap.toString());

                    if (environment.contains(capabilities.get(DEVICE).toString())) {
                        //System.setProperty("labExecution", capabilities.get("labExecution").toString());
                        System.setProperty(DEVICE_NAME, capabilities.get(DEVICE_NAME).toString());
                        System.setProperty(DEVICE_VERSION, capabilities.get(DEVICE_VERSION).toString());
                        System.setProperty(AUTOMATION_NAME, capabilities.get(AUTOMATION_NAME).toString());
                    }
                }

                break;
            default:
                System.out.println("Device não identificado...");
        }
    }

    public void getIdDevice(Collection<String> tags) {
        for (String tag : tags) {
            if (platformName.equals(IOS) && tag.toLowerCase().contains(IOS)) {
                environment = tag;
                break;
            } else if (platformName.equals(ANDROID) && tag.toLowerCase().contains("and")) {
                environment = tag;
                break;
            }
        }
    }
}
