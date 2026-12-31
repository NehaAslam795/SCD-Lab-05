package com.hitms.lms;

import java.util.ArrayList;
import java.util.List;

public class CatalogueB {

    public static List<String> addItem(List<String> catalogue, String title) {
        catalogue.add(title);
        return catalogue;
    }

    public static int itemCount(List<String> catalogue) {
        return catalogue.size();
    }

    public static void main(String[] args) {
        List<String> catalogue = new ArrayList<>();

        addItem(catalogue, "Java Programming");

        System.out.println("Catalogue Count: " + itemCount(catalogue));
    }
}