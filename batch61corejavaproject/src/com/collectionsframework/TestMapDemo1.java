package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapDemo1 {

	public static void main(String[] args) {

		Map<String, String> m1 = new HashMap<>();
		m1.put("TG", "Telangana");
		m1.put("AP", "Andhrapradesh");
		m1.put("TN", "Tamilnadu");
		m1.put("KA", "Karnataka");

		System.out.println(m1.put("br", "Bihar"));// null
		System.out.println(m1.put("AR", "ArunachalPradesh"));// null
		System.out.println(m1.put("TG", "Hyderabad"));// Telangana

		System.out.println(m1);

		System.out.println(m1.containsKey("TG"));// true
		System.out.println(m1.containsValue("Telangana"));// false
		System.out.println(m1.containsValue("Hyderabad"));// true

		System.out.println(m1.get("TN"));// Tamilnadu
		System.out.println(m1.get("TH"));// null

		System.out.println(m1.keySet());
		System.out.println(m1.values());
		System.out.println(m1.size());

		System.out.println("Represent Map one after another ");
		System.out.println("************************");
		Set<Entry<String, String>> entries = m1.entrySet();
		System.out.println(entries);
		for (Entry<String, String> entry : entries) {
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}

	}
}
