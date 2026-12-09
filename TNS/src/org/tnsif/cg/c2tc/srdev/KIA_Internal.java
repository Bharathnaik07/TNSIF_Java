package org.tnsif.cg.c2tc.srdev;

import org.tnsif.cg.c2tc.jrdev.*;

public class KIA_Internal {
	public static void main(String[] args) {
		KIA_Airbag bag=new KIA_Airbag();
		KIA_Speedlimit limit= new KIA_Speedlimit();
		limit.disp_speed();
		bag.disp_air();
	}

}
