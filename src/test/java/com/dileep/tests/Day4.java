package com.dileep.tests;

import com.utils.ConfigUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day4 {

    @Test
    public void dynamicValues(){
        System.out.println(System.getProperty("username"));
        System.out.println(System.getProperty("password"));
        System.out.println(ConfigUtils.get("env"));
        System.out.println(ConfigUtils.get("username"));
        System.out.println(ConfigUtils.get("password"));
        System.out.println(ConfigUtils.get("male"));
        System.out.println(ConfigUtils.get("female"));
    }

    @Test(groups = {"sanity"}, dataProvider = "login data")
    public void m5Day4(String username, String password) {
        System.out.println("I am from Day4 class, m5 method " + username + " :: " + password);
    }

    @DataProvider(name = "login data")
    public Object[][] getData() {
        Object[][] data = new Object[2][2];
        data[0][0] = "user1";
        data[0][1] = "pwd1";
        data[1][0] = "user2";
        data[1][1] = "pwd2";

        return data;
    }

    @Test(groups = {"abc"}, dataProvider = "dataprovider")
    public void m6Day4(Map<String, String> data) {
        System.out.println(data.get("BookName") + " | "
                + data.get("PurchasedDate") + " | "
                + data.get("Amount") + " | "
                + data.get("Location"));
    }

    @DataProvider
    public Object[] dataprovider() throws IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\91805\\Desktop\\data.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");
        int lastRowNum = sheet.getLastRowNum();
        int lastCellNum = sheet.getRow(0).getLastCellNum();
        System.out.println(lastRowNum+":::"+lastCellNum);
        Object[] data = new Object[lastRowNum];

        Map<String, String> map;
        for (int i = 1; i <= lastRowNum; i++) {
            map = new HashMap<>();
            for (int j = 0; j < lastCellNum; j++) {
                String key = sheet.getRow(0).getCell(j).getStringCellValue();
                String value = sheet.getRow(i).getCell(j).getStringCellValue();
                map.put(key, value);
                data[i - 1] = map;
            }
        }
        return data;
    }
}
