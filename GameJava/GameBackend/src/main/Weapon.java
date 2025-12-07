package main;

public class Weapon extends Item{
	private int damage;
    private int uses;
    private StatusEffect effect;
    
    public static final Weapon BASIC_SWORD = new Weapon("Basic Sword", 20, 10, null, 0.75);
    public static final Weapon BOW = new Weapon("Bow", 15, 25, null, 0.75);
    public static final Weapon KATANA = new Weapon("Katana", 25, 30, StatusEffect.BLEED, 0.50);
    public static final Weapon POISONED_KNIVES = new Weapon("Poisoned Knives", 5, 5, StatusEffect.POISON, 0.30);
    public static final Weapon WITHERING_SPLINTER = new Weapon("Withering Splinter", 25, 50, StatusEffect.WITHER, 0.03);
    public static final Weapon GUN = new Weapon("Gun", 999, 12, StatusEffect.BLEED, 0.001);
    public static final Weapon FIRST_LIGHT = new Weapon("First Light", 30, 30, new StatusEffect("Burn", -1, "Deals fire damage"), 0.10);
    public static final Weapon CRYSTAL_STAFF = new Weapon("Crystal Staff", 10, 30, StatusEffect.ENLIGHTMENT, 0.25);
    public static final Weapon ELDER_STAFF = new Weapon("Elder Staff", 15, 30, StatusEffect.NEURAL_OVERLOAD, 0.25);
    
    public Weapon(String name, int damage, int uses, StatusEffect effect, double rarity) {
        super(name, rarity);
        this.damage = damage;
        this.uses = uses;
        this.effect = effect;
    }
    
    public int getDamage() { return damage; }
    public int getUses() { return uses; }
    public StatusEffect getEffect() { return effect; }
}
