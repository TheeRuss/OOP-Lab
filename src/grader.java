/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class grader {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int Excellent = 0, Good = 0, Fair = 0, Poor = 0, input;
        System.out.print("Enter number of students: ");
        input = reader.nextInt();
        for (int i = 0;i < input;i++){
            System.out.printf("Enter score for student %d: ",i + 1);
            int score = reader.nextInt();
            if (score >= 80){
                Excellent++;
                System.out.println("Excellent");
            }
            else if (score >= 60){
                Good++;
                System.out.println("Good");
            }
            else if (score >= 50){
                Fair++;
                System.out.println("Fair");
            } else {
                Poor++;
                System.out.println("Poor");
            }
        }
        System.out.println("Summary:");
        System.out.println("Excellent: " + Excellent);
        System.out.println("Good: " + Good);
        System.out.println("Fair: " + Fair);
        System.out.println("Poor: " + Poor);
    }
}
