package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> mapCounts = new HashMap<>(); 
		for(Map<Character, Set<String>> map: mapsList){
			for (char c: map.keySet()){
				if (!mapCounts.containsKey(c)) mapCounts.put(c, new HashMap<>());
				for (String s: map.get(c)){
					if (!mapCounts.get(c).containsKey(s)) mapCounts.get(c).put(s, 1);
					else{
						int current = mapCounts.get(c).get(s);
						mapCounts.get(c).put(s, current+1);
					}
				}
				
			}
		}
		Map<Character, Integer> finalMap = new HashMap<>(); 
		for (char c: mapCounts.keySet()){
			int maxCount = 0;
			for (int count: mapCounts.get(c).values()){
				if (count > maxCount) maxCount = count;
			}
			finalMap.put(c, maxCount);
		}
		return finalMap;
	}

	static class WeirdComperator implements Comparator<Integer>{
		private final int p;

		public WeirdComperator(int p){
			this.p = p;
		}
		@Override 
		public int compare(Integer a, Integer b){
			return Double.compare(Math.cos(a%this.p), Math.cos(b%this.p));
		}
	}
	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> listCopy = new ArrayList<>();
		for (int i: lst) listCopy.add(i);
		Collections.sort(listCopy, new WeirdComperator(p));
		return listCopy;
	}
}
