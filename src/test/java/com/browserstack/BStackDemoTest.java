package com.browserstack;

import com.browserstack.SeleniumTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BStackDemoTest extends SeleniumTest {
    @Test
    public void pdfjsCrossOriginAllowed() throws InterruptedException {
        // PDF Has CORS Allowed: https://pdfobject.com/pdf/sample.pdf
        driver.get("https://mozilla.github.io/pdf.js/web/viewer.html?file=https%3A%2F%2Fpdfobject.com%2Fpdf%2Fsample.pdf");
        Thread.sleep(3000);
        System.out.println("===============================");
        System.out.println("CONSOLE - CORS Allowed");
        System.out.println("===============================");
        printBrowserConsole();
        System.out.println("\n\n");
        Thread.sleep(10000);
    }

    @Test
    public void pdfjsCrossOriginNotAllowed() throws InterruptedException {
        // PDF DOES NOT have CORS Allowed: https://cdncontribute.geeksforgeeks.org/wp-content/uploads/SQL-Manual.pdf
        driver.get("https://mozilla.github.io/pdf.js/web/viewer.html?file=https%3A%2F%2Fcdncontribute.geeksforgeeks.org%2Fwp-content%2Fuploads%2FSQL-Manual.pdf");
        Thread.sleep(3000);
        System.out.println("===============================");
        System.out.println("CONSOLE - CORS NOT Allowed");
        System.out.println("===============================");
        printBrowserConsole();
        System.out.println("\n\n");
        Thread.sleep(10000);
    }
}
