/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class cost_cal {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int input, total = 0;
        System.out.print("Enter number of items: ");
        input = reader.nextInt();
        for (int i = 0;i < input;i++){
            System.out.printf("Enter price for item %d: ",i + 1);
            total += reader.nextInt();
        }
        System.out.println("Total = " + total);
        System.out.print("Enter amount paid: ");
        input = reader.nextInt();
        System.out.println("Change = " + (input - total));
    }
}
