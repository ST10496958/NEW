/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampractise.Question2;

/**
 *
 * @author hopef
 */
public class PriceCalculator 
{
        // Method to print the prices
    public void printPrices(double[][] prices, String[] provinces, String[] propertyTypes) {
        System.out.printf("%-10s %-12s %-15s %-10s%n", "PROVINCE", "FLAT", "TOWNHOUSE", "HOUSE");
        System.out.println("-------------------------------------------------------");

        for (int i = 0; i < prices.length; i++) {
            System.out.printf("%-10s", provinces[i]);
            for (int j = 0; j < prices[i].length; j++) {
                System.out.printf("R %-12,.0f", prices[i][j]);
            }
            System.out.println();
        }
    }

    // Method to calculate and print average prices per province
    public void printAveragePrices(double[][] prices, String[] provinces) {
        System.out.println("\nAverage property prices per province:");
        for (int i = 0; i < prices.length; i++) {
            double total = 0;
            for (int j = 0; j < prices[i].length; j++) {
                total += prices[i][j];
            }
            double average = total / prices[i].length;
            System.out.printf("Average property prices in %s = R %,1.0f%n", provinces[i], average);
        }
    }
}


