/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampractise.Question2;

/**
 *
 * @author hopef
 */
public class PropertyPrices 
 {
    public static void main(String[] args)
    {
        // Data setup
        double[][] prices = {
            {800000, 1500000, 2000000},  // Gauteng
            {700000, 1200000, 1600000},  // Natal
            {750000, 1300000, 1800000}   // Cape
        };
        String[] provinces = {"Gauteng", "Natal", "Cape"};
        String[] propertyTypes = {"Flat", "Town House", "House"};

        // Create an instance of the helper class
        PriceCalculator calculator = new PriceCalculator();

        // Use methods
        calculator.printPrices(prices, provinces, propertyTypes);
        calculator.printAveragePrices(prices, provinces);
    }
}
