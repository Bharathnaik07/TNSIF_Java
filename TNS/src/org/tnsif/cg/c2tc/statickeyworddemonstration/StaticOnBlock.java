package org.tnsif.cg.c2tc.statickeyworddemonstration;

class LudoApp{
	static int maxPlayer;
	static int tokensPerPlayer;
	String playerName;
	
	//Static block
	static{
		maxPlayer=4;
		tokensPerPlayer=4;
		System.out.println("Static block: Ludo rules loaded");
		System.out.println("----------------------------");
	}
	LudoApp(String playerName){
		this.playerName=playerName;
		System.out.println("Constructor: "+playerName+" Joined");
	}
	void showPlayer() {
		System.out.println(playerName+" has "+ tokensPerPlayer+" Tokens: ");
	}
}


public class StaticOnBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LudoApp ludo1=new LudoApp("Karna");
		LudoApp ludo2=new LudoApp("Ram");
		
		ludo1.showPlayer();
		ludo2.showPlayer();
		
		System.out.println("------------------------");
		System.out.println("Max players :"+LudoApp.maxPlayer);
		
		
		
		
		

	}

}
