package com.Collection.map;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LikedHashMapp {
public static void main(String[] args) {
		
		LinkedHashMap<String, String>map=new LinkedHashMap<String,String>();
		map.put("Aadi","Java Developer");
		map.put("Rohit","UI deveoper");
		map.put("Aakash","Sql developer");
		map.put("Rahan","Java Developer");
		map.put("Aadiandjava","Java Trainer");
		map.put("AadiandPython"," Youtuber");
		
		//print map
		System.out.println(map);
		
		//print only keys
		System.out.println(map.keySet());
		
		//print only values
		System.out.println(map.values());
		
		//cheak map is empty or not
		System.out.println(map.isEmpty());
		
		//remove all key value pairs
		//map.clear();
		
		//give key it will return value
		System.out.println(map.get("Aadi"));
		
		//cheak key is present or not return result boolean
		System.out.println(map.containsKey("Aadi"));
		
		//cheak Value is present or not return result boolean
		System.out.println(map.containsValue("UI developer"));
				
		//it will return key-value pair
		System.out.println(map.remove("Aadi"));
		
		//used to replace value
		System.out.println(map.replace("Aadi","Java Trainer"));
		
		//count unique keys only
		System.out.println(map.size());
		
//		//iterate hashmap
		Set<Map.Entry<String,String>>
		s=map.entrySet();
		System.out.println(s);
		
		//foreach iterate
		for(Map.Entry<String,String>p:s)
		{
			System.out.println(p.getKey()+"="+p.getValue());
		}
		

		//for loop
		for(Map.Entry<String,String> ss:map.entrySet())
		{
			System.out.println(ss.getKey()+"="+ss.getValue());
		}
	}
	

}


