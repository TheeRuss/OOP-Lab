/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class mix_max {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int input = 0, Min = Integer.MAX_VALUE, Max = Integer.MIN_VALUE;
        while (true){
            System.out.print("Enter a number (-1 to stop): ");
            input = reader.nextInt();
            if (input == -1){
                break;
            }
            if (input > Max){
                Max = input;
            }
            if (input < Min){
                Min = input;
            }
        }
        if ((input == -1) && ((Min == Integer.MAX_VALUE) && (Max == Integer.MIN_VALUE))){
            System.out.println("No numbers were entered.");
        } else {
            System.out.println("Maximum = " + Max);
            System.out.println("Minimum = " + Min);
        }

    }
}