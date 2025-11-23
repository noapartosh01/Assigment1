//Noa Levi-214506396, Hila Ivgi- 326138377
package Ass1;

public class Character {

	private String name ;

	private int health;

	private int level;

	

	Character(){

		name="Unknown" ;

		health= 0;

		level=0;

	}

	Character (String name, int health, int level){

		this.name= name;

		if(health>=0 && health<=10) {

			this.health=health;

		}

		

		else {

		this.health=0;

		System.out.println("health not in range");

		}

		

		if(level>=0 && level<=5) {

			this.level=level;

		}

		

		else {

			this.level=0;

			System.out.println("level not in range");

			}

		

	}

	

	String getName(){

		return name;

	}

	

	int getHealth(){

		return health;

	}

	

	int getLevel() {

		return level;		

	}

	

	void levelUp() {

		if(this.level<5)

		level++;

		else

			System.out.println("max level");

	}

	

	void heal(int amount){

		if((this.health+amount)>10)

			this.health=10;

		else if((this.health+amount)<=0)

			this.health=0;

		else

			this.health+=amount;

		

	}

	@Override

	public String toString() {

		return "Name:"+ this.name+"\nHealth:"+ this.health+"\nLevel:"+this.level+"\n";

	}

}

