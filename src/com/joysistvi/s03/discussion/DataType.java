package com.joysistvi.s03.discussion;

public class DataType {

    public static void main(String[] args) {
        boolean isActive = false;
        char middleInitial = 'A';
        byte mun= 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_0000000L;
        float price = 10.12355F;
        double price2 = 69.123412341234;
        String firstName = "Reina Angeleigh";
        String lastName = "Lorica";

        System.out.println(isActive);
        System.out.println("Full Name: " + lastName + ", " + firstName + " " + middleInitial + '.' );


    }
}
