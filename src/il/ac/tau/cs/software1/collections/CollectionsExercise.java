package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> frequencies = new HashMap<>();
		for (Map<Character, Set<String>> dictionary : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dictionary.entrySet()) {
				Map<String, Integer> stringFrequencies = frequencies.computeIfAbsent(
						entry.getKey(), key -> new HashMap<>());
				for (String value : entry.getValue()) {
					stringFrequencies.merge(value, 1, Integer::sum);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : frequencies.entrySet()) {
			int maximumCount = 0;
			for (int count : entry.getValue().values()) {
				maximumCount = Math.max(maximumCount, count);
			}
			result.put(entry.getKey(), maximumCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);
		Collections.sort(sorted, (a, b) ->
				Double.compare(Math.cos(a % p), Math.cos(b % p)));
		return sorted;
	}
}
