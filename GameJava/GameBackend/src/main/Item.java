package main;

public class Item {
	protected String name;
    protected double rarity;
    
    public Item(String name, double rarity) {
        this.name = name;
        this.rarity = rarity;
    }
    
    public String getName() { return name; }
    public double getRarity() { return rarity; }
}
