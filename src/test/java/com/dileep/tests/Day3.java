package com.dileep.tests;

import org.testng.annotations.Ignore;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day3 {
    @Test
    public void m4Day3(){
        System.out.println("I am from Day3 class, m4 method");
    }
    @Test(groups = {"reg"})
    public void loanBike(){
        System.out.println("loanBike message");
    }

    @Ignore
    @Parameters({"abc","xyz"})
    @Test(groups = {"reg"})
    public void loanCar(@Optional("test1") String uname,@Optional("Test2") String pwd){
        System.out.println("loanCar message "+uname+" :: "+pwd);
    }
}
