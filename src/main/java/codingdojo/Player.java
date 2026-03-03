package codingdojo;

public class Player {
    private String name;
    private int health;
    private int strength;
    private int magic;
    private int craftingSkill;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getStrength() {
        return strength;
    }

    public void setMagic(int magic) {
        this.magic = magic;
    }

    public int getMagic() {
        return magic;
    }

    public void setCraftingSkill(int craftingSkill) {
        this.craftingSkill = craftingSkill;
    }

    public int getCraftingSkill() {
        return craftingSkill;
    }
}
