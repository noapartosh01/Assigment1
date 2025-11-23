//Noa Levi-214506396, Hila Ivgi- 326138377

package Ass1;

public class Player extends Character{

		private Item[] inventory;



			Player(String name, int health,int level){

			super(name,health,level);

			this.inventory=new Item[10];

			}

			

			Player(String name, int health,int value,Item[]inventory) {

			super(name,health,value);

			this.inventory=inventory;

			}

			

			void addItem(Item item) {

			for(int i=0; i<inventory.length; i++) {

				if(inventory[i]==null) {

					inventory[i]= item;

					break;

				}

			}

			}

			

			int calculateInnvenValue(){

				int result=0;

				for(int i=0; i<inventory.length&&inventory[i]!=null; i++) {

						result+=inventory[i].getValue();

					}

					

			return result;

			}

			

			boolean hasMagicalItem() {

				for(int i=0; i<inventory.length&&inventory[i]!=null; i++) {

					if(inventory[i].isMagical()) {

						return true;

					}

				

				}

				return false;	

			}

			@Override

			public String toString() {

				//super.toString();

				String result= super.toString()+"Inventory:";

				for(int i=0;  i<inventory.length&&inventory[i]!=null; i++) {

				result+=inventory[i].getName()+" | ";			

				}

				result+="\n";

				return result;

				

			}

		}