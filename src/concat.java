/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class concat {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        String pass = "";
        System.out.print("Enter number of digits: ");
        int input = reader.nextInt();
        for (int i = 0;i < input;i++){
            System.out.printf("Enter digit %d: ",i + 1);
            pass += reader.nextInt();
        }
        System.out.println("Final Code = " + pass);
    }
}
