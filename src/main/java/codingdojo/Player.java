package codingdojo;

import java.util.Objects;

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

    boolean fallsDown() {
        if (strength < 5) {
            this.health = health - 10;
            return true;
        }
        return false;
    }

    void applyEffect(Item item) {
        if (Objects.equals(item.getKind(), "Health")) {
            setHealth(getHealth() + item.getPower());
        } else if (Objects.equals(item.getKind(), "Strength")) {
            setStrength(getStrength() + item.getPower());
        } else if (Objects.equals(item.getKind(), "Magic")) {
            setMagic(getMagic() + item.getPower());
        } else {
            // ignore unknown item kind
        }
    }

    @Override
    public String toString() {
        return String.format("%s's Attributes:\nHealth: %d\nStrength: %d\nMagic: %d\nCrafting Skill: %d\n",
                name, health, strength, magic, craftingSkill);

    }
}
