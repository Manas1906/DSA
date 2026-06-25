package Basics;

import java.util.ArrayList;

public class ConstantTime {
    public int getFirst(int[] arr){
        return arr[0];  // O(1) - Direct access
    }

    public void addEnd(ArrayList<Integer> list, int val ){
        list.add(val);
    }

    public int sum(int a, int b){
        return a+b;
    }

    public boolean isEven(int n){
        return n%2==0;
    }
}