/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.java;

/**
 *
 * @author hp
 */import java.util.Scanner;
public class distancecalculate {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the coordinate : ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();

        System.out.print("enter the coordinate : ");
        double x2 = sc.nextDouble(), y2= sc.nextDouble();
        double distance = Math.hypot(x2-x1 , y2-y1);
         System.out.println("distance="+distance);
    }
     
}
