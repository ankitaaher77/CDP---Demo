package com.cdpdemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v121.network.Network;

import java.util.Arrays;
import java.util.Optional;

public class Main {
    public static void main (String[] args){
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();     //chromedriver setup

        driver.manage().window().maximize();

        DevTools devtools = driver.getDevTools();
        devtools.createSession();                     //create devtools session

        devtools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));

        // Block only images
      devtools.send(Network.setBlockedURLs(Arrays.asList("*.jpg","*.png","*.jpeg")));

        driver.get("https://rahulshettyacademy.com/");
    }
}
