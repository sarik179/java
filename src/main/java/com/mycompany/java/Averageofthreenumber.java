/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.java;

/**
 *
 * @author hp
 */import java.util.Scanner;
public class Averageofthreenumber {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enetr first number: ");
        double a= sc.nextDouble();
       System.out.print("Enetr second number: ");
        double b= sc.nextDouble(); 
        System.out.print("Enetr third number: ");
        double c= sc.nextDouble();
        double average =(a+b+c)/3;
         System.out.println("average="+average);
    }
    
}
