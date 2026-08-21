package com.java8.Interface.Default.methods;

public abstract class AbstractClassTest {

    public abstract void print(String printedData);

    public abstract void removePrintData(String printedData);

    public void printLocal(String printedData) {
        print(printedData);
        removePrintData(printedData);
    }

    AbstractClassTest () {
        this("printedData");
    }

    AbstractClassTest (String printedData) {

    }

    public AbstractClassTest (String printedData, int times) {
        this("printedData");
    }

}
