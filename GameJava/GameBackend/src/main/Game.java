package main;

import java.util.Random;
import java.util.Scanner;

public class Game {
	private Player player;
    private Random random;
    
    public Game(Player player) {
        this.player = player;
        this.random = new Random();
    }
    
    public void start() {
        System.out.println("Welcome to the Adventure Game!");
        while (player.getHealth() > 0) {
            encounterEvent();
        }
        System.out.println("Game Over! You traveled " + player.getLevel() + " levels.");
    }
    
    private void encounterEvent() {
        int eventType = random.nextInt(3); // 0 = Enemy, 1 = Lost Item, 2 = NPC, 3 = Merchant
        
        switch (eventType) {
            case 0 -> enemyEncounter();
            case 1 -> lostItemEvent();
            case 2 -> npcEncounter();
            case 3 -> merchantEncounter();
        }
        
        // After every event, player earns random rewards
        int moneyEarned = random.nextInt(20) + 5;
        player.setMoney(player.getMoney() + moneyEarned);
        System.out.println("You earned " + moneyEarned + " gold!");
    }
    
    private void enemyEncounter() {
        System.out.println("An enemy appears! Choose an action:");
        System.out.println("1. Fight\n2. Flee\n3. Use Item");
        int choice = getPlayerInput(3);
        
        switch (choice) {
            case 1 -> fightEnemy();
            case 2 -> flee();
            case 3 -> useItem();
        }
    }
    
    private void fightEnemy() {
        int enemyHealth = random.nextInt(50) + 50;
        int enemyDamage = random.nextInt(10) + 5;
        
        System.out.println("You engage in battle! The enemy has " + enemyHealth + " HP.");
        while (enemyHealth > 0 && player.getHealth() > 0) {
            System.out.println("Choose an attack:");
            System.out.println("1. Use Weapon\n2. Cast Spell");
            int choice = getPlayerInput(2);
            
            if (choice == 1) {
                int weaponDamage = 20; // Placeholder damage
                enemyHealth -= weaponDamage;
                System.out.println("You hit the enemy for " + weaponDamage + " damage! Enemy HP: " + Math.max(enemyHealth, 0));
            } else {
                int spellDamage = 15; // Placeholder spell damage
                int spellCost = 10;
                if (player.getEnergy() >= spellCost) {
                    enemyHealth -= spellDamage;
                    player.setEnergy(player.getEnergy() - spellCost);
                    System.out.println("You cast a spell for " + spellDamage + " damage! Enemy HP: " + Math.max(enemyHealth, 0));
                } else {
                    System.out.println("Not enough energy!");
                }
            }
            
            if (enemyHealth > 0) {
                player.setHealth(player.getHealth() - enemyDamage);
                System.out.println("Enemy attacks! You lose " + enemyDamage + " HP. Your HP: " + player.getHealth());
            }
        }
        
        if (player.getHealth() > 0) {
            System.out.println("You defeated the enemy!");
            int xpEarned = random.nextInt(20) + 10;
            player.setXp(player.getXp() + xpEarned);
            System.out.println("You earned " + xpEarned + " XP!");
        } else {
            System.out.println("You were defeated...");
            if (random.nextDouble() < 0.2) { // 20% chance to revive
                player.setHealth((int) (player.getMaxHealth() * 0.4));
                System.out.println("You barely survived and regained 40% HP!");
            } else {
                System.out.println("Game Over.");
            }
        }
    }
    
    private void flee() {
        System.out.println("You successfully escaped!");
    }
    
    private void useItem() {
        System.out.println("You check your inventory...");
        // Implement item use here
    }
    
    private void lostItemEvent() {
        System.out.println("You find a mysterious item. Pick it up? (1: Yes, 2: No)");
        int choice = getPlayerInput(2);
        if (choice == 1) {
            boolean goodItem = random.nextBoolean();
            if (goodItem) {
                System.out.println("You found a health potion!");
            } else {
                System.out.println("It was a trap! You lost 10 HP.");
                player.setHealth(player.getHealth() - 10);
            }
        }
    }
    
    private void npcEncounter() {
        System.out.println("You meet a traveler. They share some wisdom and give you XP!");
        player.setXp(player.getXp() + 10);
    }
    
    private void merchantEncounter() {
        System.out.println("A merchant offers you items. Would you like to buy?");
        // Implement merchant transactions here
    }
    
    private int getPlayerInput(int options) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
        } while (choice < 1 || choice > options);
        return choice;
    }
	
}
