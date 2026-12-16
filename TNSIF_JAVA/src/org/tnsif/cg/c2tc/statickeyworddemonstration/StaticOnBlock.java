package org.tnsif.cg.c2tc.statickeyworddemonstration;
class LudoApp{
	static  int maxPlayers;
	static int tokensprerPlayer;
	String playerName;
	 static {
		 maxPlayers=4;
		 tokensprerPlayer=4;
		 System.out.println("Static block");
	 }
		 static {
			 maxPlayers=4;
			 tokensprerPlayer=4;
			 System.out.println("static block:ludo rules loaded");
			 System.out.println("----------------");
		 }
		 LudoApp(String playername){
			 this.playerName=playername;
		 }
		 void showPlayer() {
			 System.out.println(playerName+" has "+ tokensprerPlayer+" tokens ");
			 
		 }
	 }

public class StaticOnBlock {
public static void main(String[] args) {
	LudoApp ludo1=new LudoApp("ravi");
	LudoApp ludo2=new LudoApp("meena");

	ludo1.showPlayer();
	ludo2.showPlayer();
	System.out.println("-----------");
	System.out.println("Max players :"+LudoApp.maxPlayers);
}
}
