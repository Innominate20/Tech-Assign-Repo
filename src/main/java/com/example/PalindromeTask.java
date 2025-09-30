package com.example;

public class PalindromeTask {

    public static String canBePalindrome(String s){


        int left=0;
        int right = s.length()-1;

        while (left<right){

            if (s.charAt(left) != s.charAt(right)){

                boolean check1 = check(s, left+1, right);
                boolean check2 = check(s, left, right-1);

                if (check1 || check2){
                    return "YES";
                }
                else return "NO";
            }

            left++;
            right--;
        }


        return "YES";
    }

    private static boolean check(String str, int left, int right){

        while (left<right){
            if (str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
