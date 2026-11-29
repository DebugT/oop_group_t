/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nutrition;

import java.io.Serializable;

/**
 *
 * @author Andrei Grigorita
 * @author_github github.com/S1lverCr0w
 */
public abstract class NutritionEntry implements Serializable { // make this serializable
    protected String date; // make these variables accessible by the subclass
    protected int calories;

    public NutritionEntry(String date, int calories) { // constructor
        this.date = date;
        this.calories = calories;
    }
    
    public abstract String getEntryType(); // empty method as it will be overriden by the cild class

    public String getDate() {
        return date;
    }

    public int getCalories() {
        return calories;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }
    
    @Override
    public String toString() { // change the default toString method to fit out purpose
	    return "KiloCalories: " + calories + ", Date:" + date;
    }
    
    public String getEntry() {
	    return ""; // hold on, maybe i need to use toSring
    } 
}
