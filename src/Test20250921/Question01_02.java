package Test20250921;

import java.util.Arrays;

public class Question01_02 {
	
	static int count=0;
	
	public static void main(String[] args) {
		//WAP To print all duplicate characters in a string
		//WAP To Convert String to Stream of Chars ========> toCharArray() [Line 14]
				
		String str = "my name is rishabh aggarwal";
		char[] s = str.replace(" ", "").toCharArray();
		Arrays.sort(s);		
		
		checkDuplicate(s);
				
	}
	
	public static void checkDuplicate(char[] charArray) {
		for(int i=0 ; i<charArray.length ; i++) {
			count=0;
			for(int j=i ; j<charArray.length ; j++) {
				if(charArray[i]==charArray[j])
					count++;
			}
			
			if(count > 1) {	
				System.out.println(charArray[i]);				
			}	
		}		
	}
}