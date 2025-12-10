/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
/**
 *
 * @author User
 */
public class word_concat {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        String pass = "", vovelCheck = "";
        char input = '\0';
        while (input != 'z'){
            System.out.print("Enter a character: ");
            input = reader.next().charAt(0);
            if (input == 'z'){
                break;
            }
            if (Character.isLetter(input)){
                if ("aeiou".indexOf(input) < 0){
                    vovelCheck += input;
                }
                pass += input;
            } else {
                System.out.println("Invalid input. Only lowercase a-z are allowed.");
            }
        }
        System.out.println("All characters entered: " + pass);
        System.out.println("Consonants only: " + vovelCheck);
    }
}