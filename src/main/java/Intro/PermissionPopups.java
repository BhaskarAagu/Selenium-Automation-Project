package main.java.Intro;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.google.j2objc.annotations.Property;

public class PermissionPopups {

    public static void main(String[] args) {

//		Using ChromeOptions class we can disable browser notifications

        ChromeOptions options = new ChromeOptions();
        options.addArguments("disable-notifications");
        WebDriver driver = new ChromeDriver(options);

//        Property prop = new Property();


    }

}

