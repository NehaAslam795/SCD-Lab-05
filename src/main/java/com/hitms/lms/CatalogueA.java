package com.hitms.lms;

public class CatalogueA {

    static int catalogueCount = 0;

    public static void addItem(String title) {
        catalogueCount++;
    }

    public static void main(String[] args) {
        addItem("Java Programming");
        System.out.println("Catalogue Count: " + catalogueCount);
    }
}