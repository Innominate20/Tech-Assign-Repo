package com.example;

public class MaxArea {

    public static int findMaximumArea(int [] heights){

        int max =0;
        int left =0; int right = heights.length -1;

        while (left<right){
            int minHeight = heights[left] > heights[right] ? heights[right] : heights[left];
            int area = (right - left) * minHeight;
            max = max > area ? max : area;

            if(heights[left] > heights[right]){
                right--;
            }
            else {
                left++;
            }
        }

        return max;
    }
}
