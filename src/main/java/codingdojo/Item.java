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
}
