package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        System.out.println(NameFormatter.format("Ahmad", "Jamal"));
        System.out.println(NameFormatter.format("Jr", "Jamal", "Ahmad", "Ahmadi", "Phd"));

        System.out.println(NameFormatter.format("Dr. Mel B Johnson"));
    }
}
