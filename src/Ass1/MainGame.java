//Noa Levi-214506396, Hila Ivgi- 326138377

package Ass1;

public class MainGame {

	
    public static void main(String[] args) {



        // ===== ITEMS =====

        Item wand = new Item("Wand", 5, true);

        Item potion = new Item("Potion", 2, false);

        Item gem = new Item("Gem", 7, true);



        // ===== PLAYERS =====

        Player p1 = new Player("Arin", 8, 2);

        Player p2 = new Player("Elara", 6, 3);



        p1.addItem(wand);

        p1.addItem(potion);



        p2.addItem(gem);



        // ===== ENEMY =====

        Enemy goblin = new Enemy("Goblin", 10, 4, 3);



        // ===== GAME WORLD =====

        Player[] playersArr = new Player[10];

        Enemy[] enemiesArr = new Enemy[10];



        GameWorld world = new GameWorld("Crystalpath", playersArr, enemiesArr, 2);



        world.addPlayer(p1);

        world.addPlayer(p2);



        // ===== PRINT PLAYERS =====

        world.printAllPlayers();



        System.out.println("\nTotal value of all items in the world: " + world.getTotalValueOworld());



        // ===== BATTLE =====

        simulateBattle(p1, goblin);



        // ===== PRINT WORLD =====

        System.out.println("\n" + world);

    }



    // simulateBattle לפי המטלה בלבד

    public static void simulateBattle(Player p, Enemy e) {



        System.out.println(p.getName() + " - level : " + p.getLevel() +

                " VS " + e.getName() + " - level : " + e.getLevel());



        if (p.getLevel() > e.getLevel()) {

            System.out.println(p.getName() + " wins!");

            p.levelUp(); 

        } else {

            System.out.println(e.getName() + " wins!");

        }

    }

}

