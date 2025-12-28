package BasicPractice;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class NumberOccurrenceMoreThanTwo {

	public static void main(String[] args) {
		int[] num = {1,5,23,10,4,5,78,44,65,99,102,35,78,10,5,1,102,17,44,102};	
		int[] res = {};
		int count;
		
		System.out.println("Print the Numbers whose Occurrence is more than 2:");
		
		
		//Via SET Method
		System.out.println("(1) via SET Method:");
		Set<Integer> set = new HashSet<Integer>();
		for(int i=0 ; i<num.length ; i++) {
			count=0;
			for(int j=0 ; j<num.length ; j++) {
				if(num[j]==num[i])
					count++;
			}
			
			if(count >= 2)
				set.add(num[i]);
		}
		System.out.println(set);
		
		
		//Via HashMap Method
		System.out.println("\n(2) via HASH-Map Method:");
		Map<Integer,Integer> mp = new HashMap<Integer,Integer>();
		for(int i=0 ; i<num.length ; i++) {
			count=0;
			for(int j=0 ; j<num.length ; j++) {
				if(num[j]==num[i])
					count++;
			}
			if(count > 1)
				mp.put(num[i], count);
		}
		
		System.out.println(mp);
	}
}