package com.dileep.tests;

import com.pages.LoginPage;
import org.apache.commons.logging.Log;
import org.testng.annotations.*;

public class Day1 extends BaseTest {


    @Test
    public void a() {
        System.out.println("I am from Day1 class, m1 method");
    }

    @Test(groups = {"smoke"})
    public void b() {
        System.out.println("I am from Day1 class, m2 method");
    }

    @BeforeTest(alwaysRun = true)
    public void beforeTestDemo() {
        System.out.println("########## BEFORE TEST ##########");
    }

    @AfterTest(alwaysRun = true)
    public void afterTestDemo() {
        System.out.println("########## AFTER TEST ##########");
    }

    @BeforeClass
    public void beforeClassDemo() {
        System.out.println("CCCCCCCC BEFORE class CCCCCCCC");
    }

    @AfterClass
    public void afterClassDemo() {
        System.out.println("CCCCCCCC AFTER class #CCCCCCCC");
    }
    @BeforeSuite
    public void beforeSuiteDemo() {
        System.out.println("------------------------------> BEFORE SUTIE");
    }

    @AfterSuite
    public void afterSuiteDemo() {
        System.out.println("------------------------------> AFTER SUTIE");
    }


}
