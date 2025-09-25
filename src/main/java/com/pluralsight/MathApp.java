package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        double BobSalary = (120.000);
        double GarySalary = (500.000);
        double HighestSalary = Math.max(BobSalary, GarySalary);
        System.out.println("Bob's salary:" + BobSalary);
        System.out.println("Gary's salary:" + GarySalary);
        System.out.println("The Highest salary:" + HighestSalary);
        double carprice = (5000000.5);
        double truckprice = (69696969);
        double Smallestprice = Math.min(carprice,truckprice);
        System.out.println("The cheapest transportation:" + Smallestprice);
        double radius = (7.25);
        double areaofcircle = (radius*3.14);
        System.out.println("Circle's area:" + areaofcircle);
    }
}

