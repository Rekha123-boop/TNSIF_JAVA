package org.tnsif.cg.c2tc.oops;


class PUBGPLAYER{
	int playerID;
	String playername;
	String palyerType;
	int health;
	
	PUBGPLAYER(int playerID,String playername,String palyerType,int health){
		this.playerID=playerID;
	this.playername=playername;
	this.palyerType=palyerType;
	this.health=health;
	}
	
	
}
public class ConstructorDemo {
	public static void main(String[] args) {
		PUBGPLAYER pg=new PUBGPLAYER(0, null, null, 0);
		System.out.println("playerID:"+pg.playerID);
		System.out.println("playername:"+pg.playername);
		System.out.println("palyerType:"+pg.palyerType);
		System.out.println("health:"+pg.health);
		
	}

}
