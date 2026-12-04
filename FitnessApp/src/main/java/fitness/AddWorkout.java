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
public class AddWorkout extends JFrame {
    
    private JPanel p; // panel
    private JLabel workoutTypeLabel;
    private JLabel selectedTypeLabel;
    
    private JButton runningButton;
    private JButton gymButton;
    private JButton cyclingButton;
    private JButton swimmingButton;
    
    private JLabel dateLabel;
    private JTextField dateField;

    private JLabel durationLabel;
    private JTextField durationField;
    
    private JLabel intensityLabel;
    private JComboBox<String> intensityBox;
    
    private JLabel distanceLabel;
    private JTextField distanceField;
    
    private JButton saveButton;
    
    private JButton returnButton; // back
    
    private String selectedType = "";
    
    public AddWorkout() {
        
        setSize(800, 700);
        setResizable(false);

        p = new JPanel();
        p.setLayout(null);
        add(p);
        
 
        workoutTypeLabel = new JLabel("Workout Type:");
        workoutTypeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        selectedTypeLabel = new JLabel("Selected: None");
        
        //---------------------------------------------
        runningButton = new JButton("Running");
        runningButton.setFocusPainted(false); // remove border near text
        runningButton.setBackground(new Color(48, 26, 34)); // color
        runningButton.setForeground(Color.WHITE);
        //---------------------------------------------
        gymButton = new JButton("Gym");
        gymButton.setFocusPainted(false); // remove border near text
        gymButton.setBackground(new Color(32, 30, 56)); // color
        gymButton.setForeground(Color.WHITE);
        //---------------------------------------------
        cyclingButton = new JButton("Cycling");
        cyclingButton.setFocusPainted(false); // remove border near text
        cyclingButton.setBackground(new Color(15, 51, 74)); // color
        cyclingButton.setForeground(Color.WHITE);
        //---------------------------------------------
        swimmingButton = new JButton("Swimming");
        swimmingButton.setFocusPainted(false); // remove border near text
        swimmingButton.setBackground(new Color(61, 59, 33)); // color
        swimmingButton.setForeground(Color.WHITE);
        //----------------------------------------------
        saveButton = new JButton("Save Workout");
        saveButton.setFocusPainted(false); // remove border near text
        saveButton.setBackground(new Color(9, 36, 150)); // color
        saveButton.setForeground(Color.WHITE);
        //----------------------------------------------
        returnButton = new JButton("Back");
        returnButton.setFocusPainted(false);
        returnButton.setBackground(new Color(255, 255, 255));
        returnButton.setForeground(Color.BLACK);
        
        dateLabel = new JLabel("Date:");
        dateField = new JTextField();

        durationLabel = new JLabel("Duration (min):");
        durationField = new JTextField();
        
        intensityLabel = new JLabel("Intensity:");
        String[] intensityOptions = {"Low", "Medium", "High"};
        intensityBox = new JComboBox<String>(intensityOptions);
        
        distanceLabel = new JLabel("Distance (km):");
        distanceField = new JTextField();
        distanceField.setEnabled(false);
        
        // configure our cordinates
        
        workoutTypeLabel.setBounds(325, 30, 200, 30);
        selectedTypeLabel.setBounds(200, 225, 400, 30);

        runningButton.setBounds(150, 100, 230, 50);
        gymButton.setBounds(420, 100, 230, 50);
        cyclingButton.setBounds(150, 165, 230, 50);
        swimmingButton.setBounds(420, 165, 230, 50);

        dateLabel.setBounds(200, 280, 150, 30);
        dateField.setBounds(350, 280, 250, 30);

        durationLabel.setBounds(200, 330, 150, 30);
        durationField.setBounds(350, 330, 250, 30);

        intensityLabel.setBounds(200, 380, 150, 30);
        intensityBox.setBounds(350, 380, 250, 30);

        distanceLabel.setBounds(200, 430, 150, 30);
        distanceField.setBounds(350, 430, 250, 30);

        saveButton.setBounds(250, 510, 300, 40);
        returnButton.setBounds(250, 570, 300, 40);
        
        //---------------------
        
        
        p.add(workoutTypeLabel);
        p.add(selectedTypeLabel);
        
        p.add(runningButton);
        p.add(gymButton);
        p.add(cyclingButton);
        p.add(swimmingButton);
        
        p.add(dateLabel);
        p.add(dateField);

        p.add(durationLabel);
        p.add(durationField);
        
        p.add(intensityLabel);
        p.add(intensityBox);
        
        p.add(distanceLabel);
        p.add(distanceField);
        
        p.add(saveButton);
        
        p.add(returnButton);
        
        //-----------------------
        returnButton.addActionListener(new ActionListener() { // listener-event

          public void actionPerformed(ActionEvent event) {
             returnButtonActionPerformed(event);
        }

     });
        
        saveButton.addActionListener(new ActionListener() {

          public void actionPerformed(ActionEvent event) {
             saveButtonActionPerformed(event);
        }

     });
        runningButton.addActionListener(new ActionListener() {

          public void actionPerformed(ActionEvent event) {
          selectedType = "Running";
          selectedTypeLabel.setText("Selected: " + selectedType);
          distanceField.setEnabled(true);
        }

     });
        
        gymButton.addActionListener(new ActionListener() {

          public void actionPerformed(ActionEvent event) {
          selectedType = "Gym";
          selectedTypeLabel.setText("Selected: " + selectedType);
          distanceField.setEnabled(false); // no need for GYM
          distanceField.setText(""); // clear if not empty
       }

     });

        cyclingButton.addActionListener(new ActionListener() {

          public void actionPerformed(ActionEvent event) {
          selectedType = "Cycling";
          selectedTypeLabel.setText("Selected: " + selectedType);
          distanceField.setEnabled(true);
       }

     });

        swimmingButton.addActionListener(new ActionListener() {

          public void actionPerformed(ActionEvent event) {
          selectedType = "Swimming";
          selectedTypeLabel.setText("Selected: " + selectedType);
          distanceField.setEnabled(true);
       }

     });
        
    }
        
        //------------When user save workout------------------------------------
         private void saveButtonActionPerformed(ActionEvent event) {
           if (selectedType.equals("")) { // check the choose of type before cont.
           JOptionPane.showMessageDialog(this, "Please select a workout type!");
           return;
}

          String date = dateField.getText(); // get data from text field
          
          // check for valid enter of DATE
            if (date.length() != 10) {
            JOptionPane.showMessageDialog(this, "Enter date in DD/MM/YYYY format!");
            return;
    }

            if (date.charAt(2) != '/') {
            JOptionPane.showMessageDialog(this, "Enter date in DD/MM/YYYY format!");
            return;
    }

            if (date.charAt(5) != '/') {
            JOptionPane.showMessageDialog(this, "Enter date in DD/MM/YYYY format!");
            return;
    }

          int duration;

          try {
              duration = Integer.parseInt(durationField.getText());
        } catch (Exception e) {
           JOptionPane.showMessageDialog(this, "Enter the integral number for duration!");
           return;
        }

        if (duration <= 0) {
           JOptionPane.showMessageDialog(this, "Duration can't be zero or negative!");
           return;
        }         
          
          String intensity = intensityBox.getSelectedItem().toString(); // our intensity in String
          int workoutId = FitnessMenu.manager.generateId(); // generate ID

            if (selectedType.equals("Gym")) { // cheking (if user selected "Gym" workout
               Workout workout = new Workout(date, duration, workoutId, selectedType, intensity); // if equal - create object with 5
               FitnessMenu.manager.addWorkout(workout); // and add

            } else {
               double distance = Double.parseDouble(distanceField.getText()); // to double
               CardioWorkout workout = new CardioWorkout(date, duration, workoutId, selectedType, intensity, distance); // create 6
               FitnessMenu.manager.addWorkout(workout);
    }
    JOptionPane.showMessageDialog(this, "Workout saved successfully!");
}
    
        //--------------------------------
        private void returnButtonActionPerformed(ActionEvent event) {

          FitnessMenu menu = new FitnessMenu();
          menu.setVisible(true); // "show" our new window
          setVisible(false); // "close" our current window

    }
    
}
