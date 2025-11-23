//Noa Levi-214506396, Hila Ivgi- 326138377

package Ass1;

public class GameWorld {

	String name;

	Player[]players;

	Enemy[]enemies;

	int difficulty;

	

	GameWorld(){

	name="crystalpth";

	difficulty=1;

	players=new Player[10];

	enemies=new Enemy[10];

	}

	GameWorld(String name,Player[]players, Enemy[]enemies,int difficulty) {

	this.name=name;

	this.players=players;

	this.enemies=enemies;

		if(difficulty>0&& difficulty<4) {

		this.difficulty=difficulty;

	}

	}

	

	void addPlayer(Player player) {

		for (int i=0; i<players.length;i++) {

			if(players[i]==null) {

			players[i]=player;

			break;

			}

		}

	}

	void printAllPlayers() {

	

		for(int i=0; i<players.length; i++) {

			if(players[i]!=null) {

			System.out.print("---------Player "+(i+1)+"--------\n");

			System.out.print(players[i].toString());  

			

			 }

		

		}

	}

	int getTotalValueOworld(){

		int result=0;

		for(int i=0; i<players.length; i++) {

			if( players[i]!=null) {

				result+= players[i].calculateInnvenValue();

			}

		}

		return result;		

	}

	@Override

	public String toString() {

	String str="World Name:"+ this.name+"\nDifficulty:"+this.difficulty+"\nNumber of players: ";

	int count=0;

	for(int i=0;i<players.length;i++) {

		if(players[i]!=null) {

			

			count++;

		}	

	}

	str+=count;

	return str;	

	}

	

}

