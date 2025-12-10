/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class password {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.print("Enter password: ");
        String input = reader.nextLine();
        while (!input.equals("PASS2025")){
            System.out.println("Try again.");
            System.out.print("Enter password: ");
            input = reader.nextLine();
        }
        System.out.println("Access granted.");
    }
}
