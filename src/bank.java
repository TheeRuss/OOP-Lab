/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class bank {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int save = 0, counter = 0;
        while (save < 1000){
            System.out.print("Enter deposit amount: ");
            save += reader.nextInt();
            counter++;
        }
        System.out.println("Target reached!");
        System.out.println("Total amount saved = " + save);
        System.out.println("Number of deposits = " + counter);
    }
}