package com.javacore.bmi;

import java.util.HashMap;
import java.util.Map;

import com.sun.tools.javac.util.StringUtils;

public class BMICaculator {

    public static void main(String[] args) {

        double weight = 65.0; // kg
        double height = 1.75; // m

        double bmi = weight / (height * height);
        System.out.println("Chỉ số BMI: " + bmi);

        if (bmi < 18.5) {
            System.out.println("Thể trạng: Gầy");
        } else if (bmi < 25) {
            System.out.println("Thể trạng: Bình thường");
        } else if (bmi < 30) {
            System.out.println("Thể trạng: Thừa cân");
        } else {
            System.out.println("Thể trạng: Béo phì");
        }

        int[] array = new int [5];
        add(1, 5, array);
        System.out.println(getElement(1, array));
        System.out.println(remove(1, array));
        String input = "to be or not to be";
        Map<String, Integer> map = new HashMap<>();
        for (char key : input.trim().toCharArray()) {
            int count = 0;
            String keyValid = String.valueOf(key);
            count = map.getOrDefault(keyValid, count);
            map.put(keyValid, count);
        }
    }

    public static int[] add(int index, int element, int [] array) {
        array[index] = element;
        return array;
    }

    public static int getElement(int index, int [] array) {
        return array[index];
    }

    public static int [] remove(int index, int [] array) {
    	if (index < 0 || index >= array.length) {
    		throw new IllegalArgumentException("Index không hợp lệ");
    	}

    	int[] result =  new int [array.length - 1];
   
        for (int i = 0 , j = 0; i < array.length; i++) {
        	if ( i != index) {
        		result[j++] = array[i];
        	}
        }
       return result;
    }
}
