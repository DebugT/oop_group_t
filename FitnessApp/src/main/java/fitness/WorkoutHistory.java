/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitness;

import fitness.FitnessMenu;
import javax.swing.*;
import java.awt.event.*; // listener for buttons
import java.awt.Color; // settings for color
import java.awt.Font; // settings for font

/**
 *
 * @author alexk
 */
public class WorkoutHistory extends JFrame {

    private JPanel p;
    private JLabel titleLabel;
    private JTextArea workoutArea;
    private JScrollPane scrollPane; // scrolling
    
    private JLabel searchLabel;
    private JTextField searchField;
    
    private JButton searchButton;
    private JButton deleteButton;
    
    private JButton returnButton; // back
    
    public WorkoutHistory() {

    setSize(500, 500);
    setLocation(10, 10);

    p = new JPanel();
    p.setLayout(null);
    add(p);
    
    //--------------------------------------------
    
    searchLabel = new JLabel("Search:");
    searchField = new JTextField();
    
    //-------------------------------------------
    searchButton = new JButton("Search");
    searchButton.setFocusPainted(false); // remove border near text
    searchButton.setBackground(new Color(51, 150, 67)); // color
    searchButton.setForeground(Color.WHITE);
    //--------------------------------------------
    
    deleteButton = new JButton("Delete");
    deleteButton.setFocusPainted(false); // remove border near text
    deleteButton.setBackground(new Color(107, 32, 32)); // color
    deleteButton.setForeground(Color.WHITE);
    //----------------------------------------------
    returnButton = new JButton("Back");
    returnButton.setFocusPainted(false);
    returnButton.setBackground(new Color(255, 255, 255));
    returnButton.setForeground(Color.BLACK);
    //---------------------------------------------------------
    workoutArea = new JTextArea();
    
    // Display the workouts
    String result = FitnessMenu.manager.displayWorkouts();
    workoutArea.setText(result);
    
    workoutArea.setEditable(false); // no editing workout area
    scrollPane = new JScrollPane(workoutArea); // scrolling
    //---------------------------------------------------------
    titleLabel = new JLabel("Workout History");
    titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
    //---------------------------------------------------------


    // configure cordinats
    
    
    
    searchLabel.setBounds(50, 70, 100, 30);
    searchField.setBounds(150, 70, 250, 30);

    titleLabel.setBounds(175, 10, 200, 30);
    scrollPane.setBounds(50, 120, 400, 220);
    
    searchButton.setBounds(50, 360, 180, 40);
    deleteButton.setBounds(270, 360, 180, 40);
    
    returnButton.setBounds(150, 410, 200, 40);

    p.add(searchLabel);
    p.add(searchField);
    
    p.add(titleLabel);
    p.add(scrollPane);
    
    p.add(searchButton);
    p.add(deleteButton);
    
    p.add(returnButton);

//-----------------------
        returnButton.addActionListener(new ActionListener() { // listener-event

          public void actionPerformed(ActionEvent event) {
             returnButtonActionPerformed(event);
        }

     });
        
        deleteButton.addActionListener(new ActionListener() {
          public void actionPerformed(ActionEvent event) {
            deleteButtonActionPerformed(event);
       }
     });
        
        searchButton.addActionListener(new ActionListener() { // our search button
          public void actionPerformed(ActionEvent event) {
          searchButtonActionPerformed(event);
    }
  });

}
    
        //--------------------------------
        private void returnButtonActionPerformed(ActionEvent event) {

          FitnessMenu menu = new FitnessMenu();
          menu.setVisible(true); // "show" our new window
          setVisible(false); // "close" our current window

    }
        
        private void searchButtonActionPerformed(ActionEvent event) {

        int workoutId;

        try {
        workoutId = Integer.parseInt(searchField.getText()); // convert to int
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter a valid ID!");
            return;
    }

         Workout workout = FitnessMenu.manager.searchWorkout(workoutId); // call the method from FitnessManager

         if (workout != null) {
           String result = workout.getWorkoutDetails();
           workoutArea.setText(result);
         } else {
           JOptionPane.showMessageDialog(this, "Workout not found!");
    }
}
        
         private void deleteButtonActionPerformed(ActionEvent event) {

         int workoutId;

         try {
           workoutId = Integer.parseInt(searchField.getText());
         } catch (Exception e) {
           JOptionPane.showMessageDialog(this, "Enter a valid ID!");
           return;
       }

         boolean deleted = FitnessMenu.manager.deleteWorkout(workoutId); // call method from FitnessManager

         if (deleted == true) {
            String result = FitnessMenu.manager.displayWorkouts();
            workoutArea.setText(result);
            JOptionPane.showMessageDialog(this, "Workout deleted!");
         } else {
            JOptionPane.showMessageDialog(this, "Workout not found!");
        }
         
}
    
}
