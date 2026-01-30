import java.util.Scanner;
import java.io.*;

//Project 3
//StudentGradeEntry.java
//Written by: Marcus Lane
//Date: 11/24/25

public class StudentGradeEntry
{
   public static void main(String[] args) throws IOException
    {
       Scanner keyboard = new Scanner(System.in);         // create a scanner object
         
         String name;                                     //Student First and Lane name
         int studentID;                                   //Student ID
         double trainingsAverage = 0;                     //Training category average
         double labsAverage = 0;                          //Labs category average
         double projectsAverage = 0;                      //Projects category average
         double Tests = 0;                                //Tests average
         char category;
         char moreStudents; 
         
         // Create Student object
         Student newStudent = new Student();
                                                   
         System.out.println("Greetings Faculty!");
         
         do {
            writeToFile("");
            writeToFile("Student Grade Report:");
            writeToFile("-------------------------------------------------------");
             
            System.out.print("Enter student's first and last name: ");
            name = keyboard.nextLine();
            newStudent.setName(name);
            writeToFile("Student name: " + name);
         
            System.out.print("Enter student's ID: ");
            studentID = keyboard.nextInt();
            newStudent.setstudentID(studentID);
            writeToFile("Student ID: " + studentID);
            
            System.out.print("Do you wish to enter a grade category? (y/n) ");
            category = keyboard.next().charAt(0);
               while (category != 'y' && category != 'Y' && category != 'n' && category != 'N') {
                  System.out.print("Invalid input. Please enter 'y' or 'n': ");
                  category = keyboard.next().charAt(0);  // Loop for invalid response
               }
              
               keyboard.nextLine();                                                                  
               
               while (category == 'y' || category == 'Y') {  //loop for menu
               System.out.println("Type 1 for Training");
               System.out.println("Type 2 for Labs");
               System.out.println("Type 3 for Projects");
               System.out.println("Type 4 for Tests");
               System.out.print("Enter the grade category you wish to input: ");

               int categoryType = keyboard.nextInt();
               
               switch (categoryType) {         //switch for category 
                  case 1:
                     System.out.print("Enter grade for Trainings Average: ");
                     trainingsAverage = keyboard.nextDouble();
                     newStudent.settrainingsAverage(trainingsAverage);
                     writeToFile("Training category average: " + trainingsAverage);
                     break;
                  case 2:
                     System.out.print("Enter grade for Labs Average: ");
                     labsAverage = keyboard.nextDouble();
                     newStudent.setlabsAverage(labsAverage);
                     writeToFile("Labs category average: " + labsAverage);
                     break;
                  case 3:
                     System.out.print("Enter grade for Projects Average: ");
                     projectsAverage = keyboard.nextDouble();
                     newStudent.setprojectsAverage(projectsAverage);
                     writeToFile("Projects category average: " + projectsAverage);
                     break;
                  case 4:
                     System.out.print("Enter grade for Tests Average: ");
                     Tests = keyboard.nextDouble();
                     newStudent.setTests(Tests);
                     writeToFile("Tests average: " + Tests);
                     break;
                  default:
                     System.out.println("Invalid selection. Try again.");
               }
               
               System.out.print("Do you want to enter another grade category? (y/n): ");
               category = keyboard.next().charAt(0);
               
             } while (category == 'y' || category == 'Y');
               final double WEIGHTED_AVERAGE = (newStudent.getTrainingsAverage() * 0.10) +    // Calculate weighted average
                                 (newStudent.getLabsAverage() * 0.20) +
                                 (newStudent.getProjectsAverage() * 0.40) +
                                 (newStudent.getTests() * 0.30); 
            
            writeToFile("-------------------------------------------------------");
            writeToFile("Student " + newStudent.getName() + 
                   " (ID: " + newStudent.getStudentID() + 
                   ") has a weighted average of " + WEIGHTED_AVERAGE);
                   
               // Determine letter grade     
                String letterGrade;
                if (WEIGHTED_AVERAGE < 59.5)
                  letterGrade = "F";
                else if (WEIGHTED_AVERAGE < 70)
                  letterGrade = "D";
                else if (WEIGHTED_AVERAGE < 80)
                  letterGrade = "C";
                else if (WEIGHTED_AVERAGE < 90)
                  letterGrade = "B";
                else
                  letterGrade = "A";

                writeToFile(name + "'s grade is " + letterGrade + ".");

               // Pass or Fail message
               if (WEIGHTED_AVERAGE >= 59.5)
                  writeToFile("Congratulations  " + name + " passed the class!");
               else
                  writeToFile(name + " failed the class");
               
               keyboard.nextLine(); // consume newline
               System.out.print("Do you want to enter another student? (y/n): ");
               moreStudents = keyboard.nextLine().charAt(0);
            
            } while (moreStudents == 'y' || moreStudents == 'Y');
               
            System.out.println("Thank you Faculty for using my program!!");
               
            System.out.println("\n------ Student Grade Entry ------");
            newStudent.readFromFile();     // Call the read from file
               
         } 
        public static void writeToFile(String text) throws IOException {
        FileWriter file = new FileWriter("StudentGradeEntry.txt", true);
        PrintWriter outputFile = new PrintWriter(file);
        outputFile.println(text);
        outputFile.close();
    }
 
                     
}
   

