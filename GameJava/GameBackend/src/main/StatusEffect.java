package main;

public class StatusEffect {
    private String name;
    private int duration;
    private String effectType;
    
    public StatusEffect(String name, int duration, String effectType) {
        this.name = name;
        this.duration = duration;
        this.effectType = effectType;
    }
    
    public String getName() { return name; }
    public int getDuration() { return duration; }
    public String getEffectType() { return effectType; }
    
    public static final StatusEffect BLEED = new StatusEffect("Bleed", -1, "Deals extra 10 dmg");
    public static final StatusEffect POISON = new StatusEffect("Poison", -1, "Deals 5 dmg per turn");
    public static final StatusEffect WITHER = new StatusEffect("Wither", -1, "Deals 15 dmg per turn");
    public static final StatusEffect ENLIGHTMENT = new StatusEffect("Enlightment", 3, "Magic costs 50% less energy");
    public static final StatusEffect NEURAL_OVERLOAD = new StatusEffect("Neural Overload", 3, "Magic deals 20% more dmg");
}
