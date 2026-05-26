

package com.mycompany.studentarrays;


import java.util.Arrays;
import java.util.Scanner;


public class StudentArrays {
     static String name[] = new String[10];
     static int age[] = new int[10];
     static String idnum[] = new String[10];
     
     static void capture(){
         Scanner s = new Scanner(System.in);
         System.out.println("Enter 10 students name:");
         for(int i=0; i<name.length;i++){
             name[i] = s.nextLine();}
         System.out.println("Enter 10 ages:");
         for(int i=0; i<age.length;i++){
             age[i] = s.nextInt();}
         System.out.println("Enter 10 ID Number:");
         for(int i=0; i<idnum.length;i++){
             idnum[i] = s.nextLine();}
     } 
     static void display(){
         System.out.println("Names: "+ Arrays.toString(name));
          System.out.println("Ages:"+ Arrays.toString(age));
           System.out.println("ID Numbers:"+Arrays.toString(idnum));
     }
              
     
    public static void main(String[] args) {
       capture();
       display();
    }
}
