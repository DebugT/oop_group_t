/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SleepTracker;

/**
 *
 * @author Tristan Odhiambo (github.com/DebugT)
 * Student Number : 24236560
 */

import java.io.Serializable;

// Serializable - allows Java to write objects into a file
// NightSleepLog & RestLog will inherit this
public class RestLog implements Serializable{
    
    //data memebers
    private String logID;
    private String date;
    private String notes;
    private int durationMinutes;
    
    //overloaded constructor 
    public RestLog(String logID, String date, String notes, int durationMinutes) {
        this.logID = logID;
        this.date = date;
        this.notes = notes;
        this.durationMinutes = durationMinutes;     
    }

    //compute method
    public double calculateDurationHours(){
        return this.durationMinutes/60.0;
    }
    
    //setters
    public void setLogID(String logID) {
        this.logID = logID;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    
    //getters
    public String getLogID() {
        return logID;
    }

    public String getDate() {
        return date;
    }

    public String getNotes() {
        return notes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
    
    //to String method
    @Override
    public String toString(){
        return "User Details: \nLog ID: " + logID + "\n Date: " + date + "\n Notes: " + notes + "\n Duration Minutes: " + durationMinutes + "\n Duration Hours: " + calculateDurationHours() ;
    }
    
}
