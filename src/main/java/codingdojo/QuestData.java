package codingdojo;

public class QuestData {
    private final Player player;
    private final Item item;

    public QuestData(Player player, Item item) {
        this.player = player;
        this.item = item;
    }

    void applyEffectToPlayer() {
        System.out.printf("Applying the effect of %s (%s):%n", getItemName(), getItemKind());

        item.applyEffect(player);
    }

    void fallsDownPlayer() {
        System.out.println("Player drops off a cliff.");
        if(player.fallsDown()) {
            System.out.println("Player's strength is too small. Health decreases by 10.");
        }
    }

    void repairItem() {
        System.out.println("Using the repair skill to fix the item:");

        int repairAmount = item.repair(player);

        System.out.printf("Repaired the item by %d points. Item's Durability: %d%n", repairAmount, item.getPower());
    }

    void reduceItemByUsage() {
        System.out.printf("Using the item with kind '%s' and power %d%n", item.getKind(), item.getPower());

        item.reduceByUsage();
    }

    public int getPlayerHealth() {
        return player.getHealth();
    }

    public int getPlayerStrength() {
        return player.getStrength();
    }

    public int getPlayerMagic() {
        return player.getMagic();
    }

    public String getItemName() {
        return this.item.getName();
    }

    public ItemEnum getItemKind() {
        return item.getKind();
    }

    public int getItemPower() {
        return item.getPower();
    }

}
