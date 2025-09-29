/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.thecricket;

/**
 *
 * @author sunka
 */
public abstract class AbstractCricket implements Cricket {
    private String batsmanName;
    private String stadiumName;
    private int runsScored;

    // Constructor
    public AbstractCricket(String batsmanName, String stadiumName, int runsScored) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;
    }

    // Implement getters from interface
    public String getBatsman() {
        return batsmanName;
    }

    public String getStadium() {
        return stadiumName;
    }

    public int getRunsScored() {
        return runsScored;
    }

    // Abstract method to be implemented in subclass
    public abstract void printReport();
}






    
