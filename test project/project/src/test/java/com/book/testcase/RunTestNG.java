package com.book.testcase;

import org.testng.TestNG;

import com.book.listeners.TestListener;

public class RunTestNG {

    public static void main(String[] args) {
        TestNG testng = new TestNG();
        testng.setTestClasses(new Class[] { testcase.class });
        testng.addListener(new TestListener());
        testng.run();
    }
}
