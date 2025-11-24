import java.util.Scanner;

public class GradeCalculator {
    
    // Grade calculation result class
    static class GradeReport {
        int subjects;
        double[] marksList;
        double totalMarks;
        double maxPossibleMarks;
        double averagePercentage;
        String grade;
        String gradeDescription;
        
        public GradeReport(double[] marks) {
            this.marksList = marks;
            this.subjects = marks.length;
            calculateResults();
        }
        
        private void calculateResults() {
            // Calculate total marks
            totalMarks = 0;
            for (double mark : marksList) {
                totalMarks += mark;
            }
            
            // Calculate average percentage
            averagePercentage = totalMarks / subjects;
            maxPossibleMarks = subjects * 100;
            
            // Assign grade based on average percentage
            if (averagePercentage >= 90) {
                grade = "A+";
                gradeDescription = "Outstanding";
            } else if (averagePercentage >= 80) {
                grade = "A";
                gradeDescription = "Excellent";
            } else if (averagePercentage >= 70) {
                grade = "B+";
                gradeDescription = "Very Good";
            } else if (averagePercentage >= 60) {
                grade = "B";
                gradeDescription = "Good";
            } else if (averagePercentage >= 50) {
                grade = "C";
                gradeDescription = "Average";
            } else if (averagePercentage >= 40) {
                grade = "D";
                gradeDescription = "Pass";
            } else {
                grade = "F";
                gradeDescription = "Fail";
            }
        }
    }
    
    // Display results in formatted manner
    public static void displayResults(GradeReport report) {
        System.out.println("\n============================" +
                          "================================");
        System.out.println("GRADE REPORT");
        System.out.println("============================" +
                          "================================");
        
        // Display individual marks
        System.out.print("\nSubject Marks: [");
        for (int i = 0; i < report.marksList.length; i++) {
            System.out.print(report.marksList[i]);
            if (i < report.marksList.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        
        System.out.println("Number of Subjects: " + report.subjects);
        System.out.printf("Total Marks Obtained: %.2f / %.0f\n", 
                          report.totalMarks, report.maxPossibleMarks);
        System.out.printf("Average Percentage: %.2f%%\n", report.averagePercentage);
        System.out.println("Grade: " + report.grade + " (" + 
                          report.gradeDescription + ")");
        System.out.println("============================" +
                          "================================");
    }
    
    // Display grading scale reference
    public static void displayGradingScale() {
        System.out.println("\n============================" +
                          "================================");
        System.out.println("GRADING SCALE REFERENCE");
        System.out.println("============================" +
                          "================================");
        
        String[][] gradingScale = {
            {"90-100", "A+", "Outstanding"},
            {"80-89", "A", "Excellent"},
            {"70-79", "B+", "Very Good"},
            {"60-69", "B", "Good"},
            {"50-59", "C", "Average"},
            {"40-49", "D", "Pass"},
            {"0-39", "F", "Fail"}
        };
        
        System.out.printf("\n%-20s %-10s %-15s\n", 
                          "Percentage Range", "Grade", "Description");
        System.out.println("---------------------------------------------");
        
        for (String[] row : gradingScale) {
            System.out.printf("%-20s %-10s %-15s\n", row[0], row[1], row[2]);
        }
        System.out.println("============================" +
                          "================================");
    }
    
    // Get marks from user input
    public static double[] getMarksFromUser(Scanner scanner) {
        System.out.println("\n============================" +
                          "================================");
        System.out.println("STUDENT GRADE CALCULATOR");
        System.out.println("============================" +
                          "================================");
        
        System.out.print("\nEnter the number of subjects: ");
        int numSubjects = scanner.nextInt();
        
        if (numSubjects <= 0) {
            System.out.println("Error: Number of subjects must be positive");
            return null;
        }
        
        double[] marks = new double[numSubjects];
        
        for (int i = 0; i < numSubjects; i++) {
            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + 
                                  " (out of 100): ");
                double mark = scanner.nextDouble();
                
                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                } else {
                    System.out.println("Error: Marks must be between 0 and 100");
                }
            }
        }
        
        return marks;
    }
    
    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Display grading scale
        displayGradingScale();
        
        // Get marks from user
        double[] marks = getMarksFromUser(scanner);
        
        if (marks != null) {
            // Calculate results
            GradeReport report = new GradeReport(marks);
            
            // Display results
            displayResults(report);
        }
        
        scanner.close();
        
        // Example usage with predefined marks (uncomment to test)
        // double[] exampleMarks = {85.0, 92.0, 78.0, 88.0, 90.0};
        // GradeReport exampleReport = new GradeReport(exampleMarks);
        // displayResults(exampleReport);
    }
}