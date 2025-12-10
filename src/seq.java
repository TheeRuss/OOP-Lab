/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class seq {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int amount = reader.nextInt();
        for (int i = 1;amount >= i;i++){
            System.out.print("|");
            if (i % 5 == 0){
                System.out.printf("\n");
            }
        }
        System.out.println("");
    }
}