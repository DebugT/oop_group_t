/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nutrition;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Andrei Grigorita
 * @author_github github.com/S1lverCr0w
 */
public class Nutrition {
    ArrayList<NutritionEntry> nutritionAList; // declare the main array list
    String fileName; // declare the name of the file


    public String getFileName() {
        return fileName;
    }

    public ArrayList<NutritionEntry> getNutritionAList() {
        return nutritionAList;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setNutritionAList(ArrayList<NutritionEntry> nutritionAList) {
        this.nutritionAList = nutritionAList;
    }

    public Nutrition(String FILE, ArrayList<NutritionEntry> nutritionAList) {
        this.fileName = FILE;
        this.nutritionAList = nutritionAList;
    }

    public Nutrition() {
        nutritionAList = new ArrayList<>();
        fileName = "nutrition.dat";
        loadFromFile();
    }

    public void saveToFile() {
        File file;
        FileOutputStream fStream;
        ObjectOutputStream oStream;
        
        try {
            // file and object io
            file = new File(fileName);
            fStream = new FileOutputStream(file);
            oStream = new ObjectOutputStream(fStream);

            oStream.writeObject(nutritionAList);
            
            oStream.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error while writing to file " + ex);
        }
    }

    public void loadFromFile() {
//        String fileName = "nutrition.dat";
        File file = new File(fileName);
        FileInputStream fStream;
        ObjectInputStream oStream;
        
        if (!file.exists()) { // avoid error at startup if file does not exist
            return;
        }
        try {
            // file io and onject io
//          file = new File(fileName);
            fStream = new FileInputStream(file);
            oStream = new ObjectInputStream(fStream);

            nutritionAList = (ArrayList<NutritionEntry>) oStream.readObject(); // read the objects from the stream into our array list

            oStream.close(); // close the stream to not cause any memory issues
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error while reading file " + e);
        } catch (ClassNotFoundException ex) {
            System.getLogger(Nutrition.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public void addEntry(NutritionEntry entry) { // push the entry to our list
        nutritionAList.add(entry);
        saveToFile();
    }
    
    public String displayAll() { // show all the items in the array list in out Text Area
        if (nutritionAList.isEmpty()) { // check if the array list has anything store in it 
            return "No entries yet.";
        }
        String displayStr = ""; // declare it as an empty string instead of it being null
        for (int i = 0; i < nutritionAList.size(); i++) {
            NutritionEntry e = nutritionAList.get(i);
            displayStr += (i + 1) + ". " + e.getEntryType() + ": " + e + "\n";
        }
        return displayStr;
    }
    
    public String displayByType(String type) {
        String displayStr = "";
        for (int i = 0; i < nutritionAList.size(); i++) {
            NutritionEntry e = nutritionAList.get(i);
            if (e.getEntryType().equalsIgnoreCase(type)) {
                displayStr += (i + 1) + ". " + e.getEntryType() + ": " + e + "\n";
            }
        }
        if (displayStr.isEmpty()) { // error messages
            return "No " + type + " entries.";
        }
        return displayStr; // return the built string
    }
    
    public void deleteEntry(int index) {
        if (index < 0 || index >= nutritionAList.size()) {
            return;
        }
        nutritionAList.remove(index);
        saveToFile();
    }
}
