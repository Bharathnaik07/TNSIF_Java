package org.tnsif.cg.c2tc.logical;

public class FrequecyOfChracters {

	public static void main(String[] args) {
		String str="madam";
		char[] ch=str.toCharArray();
		
		for(int i=0;i<ch.length;i++) {
			int count=0;
//			if(str.indexOf(ch[i])<i) {         This is inbuilt method
//				continue;
//			}
			boolean counted=false;
			for(int k=0;k<i;k++) {
				if(ch[k]==ch[i]) {
					counted=true;
					break;
				
			}
			}
			if(counted) {
				continue;
			}
			else {
				for(int j=0;j<ch.length;j++) {
					if(ch[i]==ch[j]) {
						count++;
					}
				}
				System.out.println(ch[i]+" : "+count);
			}			
		}
	}

}
