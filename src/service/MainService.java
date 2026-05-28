package service;

import java.util.HashMap;

import model.City;
import model.Country;

public class MainService {
	
	public static void main(String[] args){
		HashMap<String, City> hashMap = new HashMap<String, City>();

		City city1 = new City("Riga", 123f, "LV-1053", Country.Latvia);
		City city2 = new City("Ventspils", 55f, "LV-3600", Country.Latvia);
		City city3 = new City("Pope", 3f, "LV-2300", Country.Latvia);

		
		hashMap.put(city1.getTitle(), city1);
		hashMap.put(city2.getTitle(), city2);
		hashMap.put(city3.getTitle(), city3);
		
		System.out.println(hashMap.get("Ventspils"));
		System.out.println(hashMap.keySet());
		
		if(!hashMap.containsKey("Liepaja")) {
			hashMap.put(null, new City("Saldus",85f,"LV-3100",Country.Latvia));
		}
		
		
		hashMap.put(null, new City("Tukums",12f,"LV-3300",Country.Latvia));
		
		System.out.println(hashMap.entrySet());
				
	}

}
