import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args) {
        //Lets start by scanning for user input 
        Scanner classes = new Scanner (System.in);
        System.out.println("Please input the number of classes you are taking: ");
        int totalClasses = classes.nextInt();
        
        int totalSum = 0;

        for (int i = 0; i < totalClasses; i++)
    
        {
        System.out.println("Please input a grade: ");
        int grade = classes.nextInt();
        totalSum += grade;
        
        } 

        int average = totalSum / totalClasses;
        System.out.println("Your total average is: "  + average);

}

}