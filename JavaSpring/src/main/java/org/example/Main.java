package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Character,Integer> map = new HashMap<>();
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        String str = sc.nextLine();
        int result = 0;
        if(str.length()==1)
           System.out.println(map.get(str));
        else {
            for (int i = 0; i < str.length() - 1; i++) {
                if (map.containsKey(str.charAt(i))) {
                        if (map.get(str.charAt(i)) < map.get(str.charAt(i + 1)))
                            result = result - map.get(str.charAt(i));

                        else
                            result = result + map.get(str.charAt(i));
                }
            }
            result=result+map.get(str.charAt(str.length()-1));
        }
        System.out.println(result);
        }

}