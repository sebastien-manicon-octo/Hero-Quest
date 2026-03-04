package codingdojo;

public class QuestData {
    private Player player;
    private Item item;

    public QuestData(Player player, Item item) {
        this.player = player;
        this.item = item;
    }

    void applyEffectToPlayer() {
        System.out.println(String.format("Applying the effect of %s (%s):", getItemName(), getItemKind()));

        player.applyEffect(item);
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

        System.out.println(String.format("Repaired the item by %d points. Item's Durability: %d", repairAmount, item.getPower()));
    }

    void reduceItemByUsage() {
        System.out.println(String.format("Using the item with kind '%s' and power %d", item.getKind(), item.getPower()));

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

    public String getItemKind() {
        return item.getKind();
    }

    public int getItemPower() {
        return item.getPower();
    }

}
