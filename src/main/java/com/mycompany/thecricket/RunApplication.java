/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.thecricket;
import java.util.Scanner;
/**
 *
 * @author sunka
 */
public class RunApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // User input
        System.out.print("Enter the cricketer name: ");
        String batsman = input.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = input.nextLine();

        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int runs = input.nextInt();

        // Create object
        CricketRunsScored report = new CricketRunsScored(batsman, stadium, runs);

        // Print report
        report.printReport();
    }
}
    

