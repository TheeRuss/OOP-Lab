/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class SolutionFinder {
    public static void main(String[] args) {
        double a = 4, b = 8, c = 3;
        double square = Math.pow(b,2) - 4 * a * c;
        double x1 = (-b + Math.sqrt(square)) / (2 * a);
        double x2 = (-b - Math.sqrt(square)) / (2 * a);
        System.out.println(x1);
        System.out.println(x2);
    }
}
