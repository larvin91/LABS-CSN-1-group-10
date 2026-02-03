import java.util.Scanner;

public class Question1 {
    
    static char getGrade(double score) {
        if (score >= 70 && score <= 100) {
            return 'A';
        } else if (score >= 60 && score < 70) {
            return 'B';
        } else if (score >= 50 && score < 60) {
            return 'C';
        } else if (score >= 40 && score < 50) {
            return 'D';
        } else {
            return 'F';
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter student score: ");
        double score = scanner.nextDouble();

        
        char grade = getGrade((double)score);
        
        System.out.println("Grade: " + grade);
        
        scanner.close();
    }
}
    
