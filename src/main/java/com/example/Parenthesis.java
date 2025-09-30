package com.example;

public class Parenthesis {

    public static char lfSide = '{';
    public static char rtSide = '}';

    public static void generate(int n){

        generateHelper(n, 0,0,"");
    }

    private static void generateHelper(int n, int lfCounter, int rhCounter, String str){

        if (str.length() == 2* n){
            System.out.println(str);
            return;
        }

        if (lfCounter<n){
            generateHelper(n, lfCounter+1, rhCounter, str+lfSide);
        }

        if (rhCounter<lfCounter){
            generateHelper(n, lfCounter, rhCounter+1, str+rtSide);
        }
    }

}
