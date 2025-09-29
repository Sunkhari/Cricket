/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.thecricket;

/**
 *
 * @author sunka
 */
    public class CricketRunsScored extends AbstractCricket {

    public CricketRunsScored(String batsmanName, String stadiumName, int runsScored) {
        super(batsmanName, stadiumName, runsScored);
    }

    public void printReport() {
        System.out.println("\n=== BATSMAN RUNS SCORED REPORT ===");
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
    }

    }