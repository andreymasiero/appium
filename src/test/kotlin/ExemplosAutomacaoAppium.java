import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.remote.RemoteWebElement;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Map;

public class ExemplosAutomacaoAppium {
    AndroidDriver driver;

    @Before
    public void before() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName("Android");
            options.setPlatformVersion("13.0");
            options.setAutomationName("UIAutomator2");
            options.setDeviceName("emulator-5554");
            options.setAppPackage("io.appium.android.apis");
            options.setAppActivity(".ApiDemos");

            driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));

            // Permissões iniciais (apenas se aparecerem)
            try {
                driver.findElement(AppiumBy.id("com.android.permissioncontroller:id/continue_button")).click();
                driver.findElement(AppiumBy.id("android:id/button1")).click();
            } catch (Exception ignored) {
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void primeiroExemplo() {

        driver.findElement(AppiumBy.accessibilityId("App")).click();
        driver.findElement(AppiumBy.accessibilityId("Activity")).click();
        driver.findElement(AppiumBy.accessibilityId("Hello World")).click();

        Assert.assertEquals("Hello World",
                driver.findElement(AppiumBy.id("io.appium.android.apis:id/text")).getText());

        String activity = driver.currentActivity();
        Assert.assertEquals(".app.HelloWorld", activity);
    }

    @Test
    public void scrollDown() {

        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        // Scroll correto – "WebView" começa com W maiúsculo no ApiDemos
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"WebView\"));"
        )).click();  // opcional: já clica no item

    }

    @Test
    public void DragAndDrop() {
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();


        RemoteWebElement source = (RemoteWebElement) driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1"));
        RemoteWebElement destination = (RemoteWebElement) driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_2"));

        driver.executeScript("gesture: dragAndDrop", Map.of("sourceId", source.getId(), "destinationId", destination.getId()));
    }

    @Test
    public void webViewTest() {
        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"WebView\"));"
        )).click();  // opcional: já clica no item
        Object[] handles = driver.getContextHandles().toArray();
        System.out.println(handles[0] + "-"+handles[1]);
        String webViewContext = (String) handles[1];
        driver.context(webViewContext);

        Assert.assertTrue(driver.getPageSource().contains("Hello World"));
        driver.context((String) handles[0]);
    }

    @After
    public void after() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Test
    public void recorded() {
        var el1 = driver.findElement(AppiumBy.accessibilityId("Views"));
        el1.click()
        var el2 = driver.findElement(AppiumBy.accessibilityId("Drag and Drop"));
        el2.click();
        var el3 = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1"));
        el3.click();
    }
    
}
