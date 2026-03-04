package codingdojo;

public class Item {
    private String name;
    private String kind;
    private int power;

    public void setName(String itemName) {
        this.name = itemName;
    }

    public String getName() {
        return name;
    }

    public void setKind(String itemKind) {
        this.kind = itemKind;
    }

    public String getKind() {
        return kind;
    }

    public void setPower(int itemPower) {
        this.power = itemPower;
    }

    public int getPower() {
        return power;
    }

    void reduceByUsage() {
        power /= 2;

        if (power == 0) {
            kind = "Junk";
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
}
