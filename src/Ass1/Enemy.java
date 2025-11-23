//Noa Levi-214506396, Hila Ivgi- 326138377

package Ass1;

public class Enemy extends Character{

	private int damage;

	 
	Enemy(String name, int health, int level, int damage){

	super(name,health,level);

	if(damage>0&&damage<6) {

	this.damage=damage;

	}

	else

	System.out.println("damage not in range");

	}

	

	int getDamage() {

	return damage;

	}

	public String toString() {

		super.toString();

		return "Damage:"+this.damage;

	}

	

}

