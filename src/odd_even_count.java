/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class odd_even_count {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int input, oddCounter = 0, evenCounter = 0;
        while (true){
            input = reader.nextInt();
            if (input == -1){
                break;
            }
            if (input % 2 == 0){
                evenCounter++;
            } else {
                oddCounter++;
            }
        }
        System.out.printf("Odd number = %d and Even number = %d\n",oddCounter, evenCounter);
    }
}
