package main;

public class Tools extends Item{
	private int effectValue;
    private StatusEffect effect;
    
    public static final Tools HEALTH_POTION = new Tools("Health Potion", 20, null, 1.00);
    public static final Tools LARGE_HEALTH_POTION = new Tools("Large Health Potion", 50, null, 1.00);
    public static final Tools ENERGY_POTION = new Tools("Energy Potion", 50, null, 1.00);
    public static final Tools LARGE_ENERGY_POTION = new Tools("Large Energy Potion", 150, null, 1.00);
    public static final Tools FLASK_OF_ENLIGHTMENT = new Tools("Flask of Enlightment", 0, StatusEffect.ENLIGHTMENT, 1.00);
    public static final Tools FLASK_OF_STRENGTH = new Tools("Flask of Strength", 0, new StatusEffect("Strength", 3, "Increases damage"), 1.00);
    
    public Tools(String name, int effectValue, StatusEffect effect, double rarity) {
        super(name, rarity);
        this.effectValue = effectValue;
        this.effect = effect;
    }
    
    public int getEffectValue() { return effectValue; }
    public StatusEffect getEffect() { return effect; }
}
