package codingdojo;

import java.util.Objects;

public class Item {
    private String name;
    private ItemEnum kind;
    private int power;

    public Item(String name, ItemEnum kind, int power) {
        this.name = name;
        this.kind = kind;
        this.power = power;
    }

    public String getName() {
        return name;
    }

    public ItemEnum getKind() {
        return kind;
    }

    public int getPower() {
        return power;
    }

    void reduceByUsage() {
        power /= 2;

        if (power == 0) {
            kind = ItemEnum.Junk;
        }
    }

    int repair(Player player) {
        int repairAmount = -5 + ((player.getCraftingSkill() * 2) + 1);

        this.power = power + repairAmount;
        return repairAmount;
    }

    @Override
    public String toString() {
        return String.format("Item: %s\nKind: %s\nPower: %d\n", name, kind, power);
    }

    void applyEffect(Player player) {
        kind.applyEffect(player, power);
    }

}
