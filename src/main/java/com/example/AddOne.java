package com.example;

public class AddOne {

    public static int [] returnNumberAsArray(int []arr){

        int lastIndex = arr.length-1;

        if (arr[lastIndex] != 9){
            arr[lastIndex] = arr[lastIndex] + 1;
            return arr;
        }
        int [] newArray;


        boolean consistsOfNines = true;
        for (int ind=0;ind<arr.length;ind++){
            if (arr[ind] !=9) {
                consistsOfNines = false;
                break;
            }
        }

        if (consistsOfNines){
            newArray = new int[arr.length+1];
        }
        else {
            newArray = arr;
        }

        int newArrayLength = newArray.length-1;

        int remainder =1;

        for (int ind=lastIndex ;ind>=0;ind--){

            int resultNum = (arr[ind] + remainder) % 10;
            remainder = (arr[ind] + remainder) / 10;

            newArray[newArrayLength] = resultNum;

            if (remainder == 0){
                return newArray;
            }

            newArrayLength--;
        }

        newArray[0] = remainder;

        return newArray;
    }
}
