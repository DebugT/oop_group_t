/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitness;
import java.util.*;
import java.io.*;

/**
 *
 * @author alexk
 */

public class FitnessManager {

    // List for storage all workouts
    private ArrayList<Workout> workouts;

    // Constructor
    public FitnessManager() {
        workouts = new ArrayList<Workout>();
        loadWorkouts(); // automatically load
    }
    
    // Add train in list
    public void addWorkout(Workout workout) {
        workouts.add(workout);
        saveWorkouts(); // and save in file
        
        
    }
    public String displayWorkouts() {

    String result = "";

    // Walking throught every training
    for (int index = 0; index < workouts.size(); index = index + 1) {

        Workout workout = workouts.get(index);

        result = result + workout.getWorkoutDetails();
        result = result + "--------------------\n";
    }

    return result;
    }
    
    
    // 
    public Workout searchWorkout(int workoutId) {

    
    for (int index = 0; index < workouts.size(); index = index + 1) {

        Workout workout = workouts.get(index);

        // if got equal - return
        if (workout.getWorkoutId() == workoutId) {
            return workout;
        }
     }

    // If didn't find:
    return null;
   }
    
    
  
    public boolean deleteWorkout(int workoutId) {

    // Find our training
    Workout workout = searchWorkout(workoutId);

    // Checking
    if (workout != null) {

        // Delete if not null
        workouts.remove(workout);
        saveWorkouts(); //

        return true;
    }

    // If not found: 
    return false;
   }
    
    // Generate ID for every new workout
    public int generateId() {

    int newId = 1;

    while (searchWorkout(newId) != null) { // checking if exist

        newId = newId + 1;
    }

    return newId;
}
    
    public void saveWorkouts() {

    File outfile;
    FileWriter fw;
    BufferedWriter bw;

    try {
        outfile = new File("workouts.txt"); // name
        fw = new FileWriter(outfile, false);
        bw = new BufferedWriter(fw);

        for (int index = 0; index < workouts.size(); index = index + 1) { // check the all ArraList

            Workout workout = workouts.get(index); // get ojbect from Array

            String line = workout.getWorkoutId() + ","
                    + workout.getWorkoutType() + ","
                    + workout.getDate() + ","
                    + workout.getDuration() + ","
                    + workout.getIntensity();

            if (workout instanceof CardioWorkout) { // if the type of workout Cardio
                CardioWorkout cardio = (CardioWorkout) workout;
                line = line + "," + cardio.getDistance();
            }

            bw.write(line); // write string
            bw.newLine(); //  get on new string
        }

        bw.close(); // close file

    } catch (IOException e) {
        System.out.println("Error writing to file!");
    }
}
    
    public void loadWorkouts() {

    File infile;
    FileReader fr;
    BufferedReader br;
    String line;

    try {
        infile = new File("workouts.txt");
        fr = new FileReader(infile);
        br = new BufferedReader(fr);

        workouts.clear();

        line = br.readLine();

        while (line != null) {

            String[] parts = line.split(",");

            int workoutId = Integer.parseInt(parts[0]);
            String workoutType = parts[1];
            String date = parts[2];
            int duration = Integer.parseInt(parts[3]);
            String intensity = parts[4];

            if (workoutType.equals("Gym")) {
                Workout workout = new Workout(date, duration, workoutId, workoutType, intensity);
                workouts.add(workout);
            } else {
                double distance = Double.parseDouble(parts[5]);
                CardioWorkout workout = new CardioWorkout(date, duration, workoutId, workoutType, intensity, distance);
                workouts.add(workout);
            }

            line = br.readLine();
        }

        br.close();

    } catch (FileNotFoundException e) {
        System.out.println("File not found!");
    } catch (Exception e) {
        System.out.println("Error reading file!");
    }
}
    

 }
    
