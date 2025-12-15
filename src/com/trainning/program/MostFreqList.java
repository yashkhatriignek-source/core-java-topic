package com.trainning.program;

import java.util.*;

public class MostFreqList {

    public static void main(String[] args) {

        List<Integer> number = Arrays.asList(1,3,2,5,4,3,6,3,8,3);

        Map<Integer,Integer> freqMap = new HashMap<>();

        for (int num:number){
            freqMap.put(num,freqMap.getOrDefault(num,0)+1);
        }
        int mostFrequent=number.get(0);
        int maxCount = 0;

        for (Map.Entry<Integer, Integer> entry: freqMap.entrySet()){
            if (entry.getValue() > maxCount){
                 maxCount = entry.getValue();
                 mostFrequent = entry.getKey();
            }
        }
        System.out.println("Most Frequency element:"+ mostFrequent);
        System.out.println("Frequency :" + maxCount);
    }
}
