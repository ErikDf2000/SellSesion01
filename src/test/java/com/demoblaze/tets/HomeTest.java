package com.demoblaze.tets;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.v137.network.model.CachedResource;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import java.time.Duration;

public class HomeTest {

    WebDriver Driver; //se creo un objeto de tipo webdriver
    int Time_out = 10;
    String EXPECTED_TITLE = "STORE";


    //pre condiciones
    @BeforeMethod
    public void setUp(){
        //edgeDriver()

        //ChromeDriver()
        //ChromeOptions options = new ChromeOptions(); //declaro objeto e instancio
        //options.setBrowserVersion("139");

        //FirefoxDriver()
        //FirefoxOptions options = new FirefoxOptions(); //declaro objeto e instancio
        //options.setBrowserVersion("nightly");

        //Driver = new ChromeDriver(options); //imstamcia del objeto webdriver
        Driver = new ChromeDriver(); //imstamcia del objeto webdriver
        Driver.manage().window().maximize();//maximiza la pantalla del navegador
        Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Time_out));// hasta ubicar el primer elemento
        Driver.get("https://www.demoblaze.com/");
    }



    //test
    @Test
    public void verifyLog(){
        //buscamos el link de logo
        WebElement logolink= Driver.findElement(By.className("navbar-brand"));
        // assertion
        Assert.assertTrue(logolink.isDisplayed());

        //verificacion

    }
    @Test
    public void verifyTitle(){
        Assert.assertEquals(Driver.getTitle(),EXPECTED_TITLE);
    }


    //post condiciones
    @AfterMethod
    public void TearDown(){
        //Driver.close(); //cierra la ventana de la instancia creada
        //Driver.quit(); //termina la istancia creada y deja el puerto libre
    }


}
