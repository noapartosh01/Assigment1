//Noa Levi-214506396, Hila Ivgi- 326138377
package Ass1;

public class Item {

	 private String name;

	 private int value;

	 private boolean isMagical;



	 	Item(){

		 name="unkonon";

		 value= 0;

		 isMagical=false;

	 	}

	 

	 	Item(String name, int value, boolean isMagical){

		 this.name=name;

		 this.value= value;

		 this.isMagical=isMagical;

	 	}

	 

	@Override 

		public String toString() {

		String result="\nname:"+ this.name+"\nvalue:" +this.value;

			if(isMagical) {

			result+="\nmagical item";

			}

			else {

			result+="non-magical item";

			}



		return result;

		}

		

		int getValue() {

			return this.value;

		}

		

		void setValue(int value) {

			if(value<0) {

				this.value=0;

				System.out.println("value not in range");

			}

			else {

				this.value=value;

			}

		}	

		

		public boolean isMagical(){

		return this.isMagical;

			}

		

		String getName() {

			return this.name;

		}

	}