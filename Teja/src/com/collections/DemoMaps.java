package com.collections;
import java.util.*;

public class DemoMaps {

	public static void main(String[] args) {
   
    Map<String, Integer> map = new HashMap<>();
    map.put("a", 1);
    map.put("b", 1);
    map.put("c", 5);
    List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
    list.sort(Map.Entry.<String, Integer>comparingByValue().reversed());

	}

}
