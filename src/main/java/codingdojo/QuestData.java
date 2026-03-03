package codingdojo;

public class QuestData {
    private Player player;
    private Item item;

    public QuestData() {
        this(new Player(), new Item());
    }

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

    public String getPlayerName() {
        return player.getName();
    }

    public void setPlayerName(String playerName) {
        player.setName(playerName);
    }

    public int getPlayerHealth() {
        return player.getHealth();
    }

    public void setPlayerHealth(int playerHealth) {
        player.setHealth(playerHealth);
    }

    public int getPlayerStrength() {
        return player.getStrength();
    }

    public void setPlayerStrength(int playerStrength) {
        player.setStrength(playerStrength);
    }

    public int getPlayerMagic() {
        return player.getMagic();
    }

    public int getPlayerCraftingSkill() {
        return player.getCraftingSkill();
    }

    public String getItemName() {
        return this.item.getName();
    }

    public String getItemKind() {
        return item.getKind();
    }

    public void setItemKind(String itemKind) {
        this.item.setKind(itemKind);
    }

    public int getItemPower() {
        return item.getPower();
    }

    public void setItemPower(int itemPower) {
        this.item.setPower(itemPower);
    }
}
