import java.io.File;
import java.util.Scanner;
import java.io.*;

// Marcus Lane
// Project 3
// Student.java
// 11-24-2025

public class Student {
   
   // Instance-field variable
   private String name;
   private int studentID;
   private double trainingsAverage;
   private double labsAverage;
   private double projectsAverage;
   private double Tests;
   
   // Method 
   public void setName(String n) {
      name = n;
   }
   
   public void setstudentID(int id) {
      studentID = id;
   }
   
   public void settrainingsAverage(double training) {
      trainingsAverage = training;
   }
   
   public void setlabsAverage(double labs) {
      labsAverage = labs;
   }
   
   public void setprojectsAverage(double projects) {
      projectsAverage = projects;
   }
   
   public void setTests(double test) {
      Tests = test;
   }
   
   // Accessor
   public String getName() {
      return name;
   }
   
   public int getStudentID() {
      return studentID;
   }
   
   public double getTrainingsAverage() {
      return trainingsAverage;
   }
   
   public double getLabsAverage() {
      return labsAverage;
   }
   
   public double getProjectsAverage() {
      return projectsAverage;
   }
   
   public double getTests() {
      return Tests;
   }
   
   // readFromFile
   public void readFromFile() throws IOException {
      File file = new File("StudentGradeEntry.txt");
      Scanner fileReader = new Scanner(file);
      
      while (fileReader.hasNextLine()) {
         System.out.println(fileReader.nextLine());
      }
      
      fileReader.close();
   }
}
