/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
import java.util.*;
public class time {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int time1 = input.nextInt();
        int time2 = input.nextInt();
        int mix = time1 + time2;
        int hour = mix / 3600;
        int minute = (mix % 3600) / 60;
        int sec = (mix % 3600) % 60;
        System.out.println("It is "+ hour +" hours "+ minute +" minutes and "+ sec +" seconds.");
    }
}
