import java.util.ArrayList;
import java.util.Scanner;

public class Student_grade_tracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        // Creating array for adding multiple student name and student grades 

        ArrayList<String>names = new ArrayList<>();
        ArrayList<Double> grades = new ArrayList<>();
        

        System.out.println("How many students do you want to enter ?");
        int count = scanner.nextInt();
        scanner.nextLine();

        // Loops to take input for each student 
        for (int i = 0 ; i < count ; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");

            System.out.println("Enter name: ");
            String name = scanner.nextLine();
            names.add(name);

            System.out.println("Enter grade ");
            double grade = scanner.nextDouble();
            scanner.nextLine();
            grades.add(grade);
        }

        // Calculating total,highest and lowest 
        double sum = 0 ;
        double highest = grades.get(0);
        double lowest = grades.get(0);

        for(int i = 0 ; i < grades.size() ; i++) {
            double currentGrade = grades.get(i);
            sum = sum + currentGrade;

            if (currentGrade > highest) {
                highest = currentGrade ;

            }
            if(currentGrade < lowest) {
                lowest = currentGrade;
            }
        }
        double average = sum / grades.size();

        System.out.println("\n --- Grade Summmary Report ---");
        for (int i = 0 ; i< names.size(); i++) {
            System.out.println(names.get(i) + ":" + grades.get(i));
        }
        System.out.println("Average Grade " + average);
        System.out.println("Highest Grade " + highest);
        System.out.println("Lowest Grade: " + lowest);


    }

    
    
}
