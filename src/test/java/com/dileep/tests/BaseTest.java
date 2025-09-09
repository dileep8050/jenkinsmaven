package com.dileep.tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    @BeforeMethod(alwaysRun = true)
    public void setup(){
        System.out.println("SSSSSSSSSSSSSSSSSSSSSSSSSSSS  Setup");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        System.out.println("TTTTTTTTTTTTTTTTTTTTTTTTTTTT teard");
    }
}
