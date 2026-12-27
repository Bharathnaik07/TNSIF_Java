package org.tnsif.cg.c2tc.logical;

public class FrequencyOfEachCharacterString {

	public static void main(String[] args) {
		String str = "jhfgggg";
		char[] s = str.toCharArray();

		for (int i = 0; i < s.length; i++) {
			if(str.indexOf(s[i])<i) {
				continue;
			}
						
			int count = 0;
			for (int j = 0; j < s.length; j++) {
				if (s[i] == s[j]) {
					count++;

				}

			}
			System.out.println("char " + s[i] + " repeats " + count);

		}

	}
}
