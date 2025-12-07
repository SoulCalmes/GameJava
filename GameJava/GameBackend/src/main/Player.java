package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Player {
	private String name;
    private int health, maxHealth;
    private int energy, maxEnergy;
    private int xp, level, money;
    private List<Item> inventory;
    private List<StatusEffect> activeEffects;

    public Player(String name) {
        this.name = name;
        this.maxHealth = 100;  // Set default max health
        this.health = maxHealth;
        this.maxEnergy = 50;    // Set default max energy
        this.energy = maxEnergy;
        this.xp = 0;
        this.level = 1;
        this.money = 50;
        this.inventory = new ArrayList<>();
        this.activeEffects = new ArrayList<>();
    }

    // Getters
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getEnergy() { return energy; }
    public int getMaxEnergy() { return maxEnergy; }
    public int getXp() { return xp; }
    public int getLevel() { return level; }
    public int getMoney() { return money; }
    public List<Item> getInventory() { return inventory; }
    public List<StatusEffect> getActiveEffects() { return activeEffects; }

    // Setters
    public void setHealth(int health) { 
        this.health = Math.min(health, maxHealth); // Prevents exceeding maxHealth
    }
    public void setEnergy(int energy) { 
        this.energy = Math.min(energy, maxEnergy); // Prevents exceeding maxEnergy
    }
    public void setXp(int xp) { this.xp = xp; }
    public void setLevel(int level) { this.level = level; }
    public void setMoney(int money) { this.money = money; }

    // Level Up System
    public void levelUp() {
        level++;
        System.out.println("You leveled up! Choose an upgrade:");
        System.out.println("1. +10 Max Health");
        System.out.println("2. +10 Max Energy");
        System.out.println("3. +5 Damage for all moves");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                maxHealth += 10;
                System.out.println("Max Health increased to " + maxHealth);
                break;
            case 2:
                maxEnergy += 10;
                System.out.println("Max Energy increased to " + maxEnergy);
                break;
            case 3:
                System.out.println("Damage increased! (Implementation needed)");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // Healing System
    public void heal(int amount) {
        setHealth(this.health + amount);
        System.out.println("You healed " + amount + " HP! Current HP: " + health + "/" + maxHealth);
    }

    // Energy Recovery
    public void restoreEnergy(int amount) {
        setEnergy(this.energy + amount);
        System.out.println("You restored " + amount + " Energy! Current Energy: " + energy + "/" + maxEnergy);
    }
}
