package codingdojo;

public class QuestData {
    private Player player = new Player();

    private Item item = new Item();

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

    public void setPlayerMagic(int playerMagic) {
        player.setMagic(playerMagic);
    }

    public int getPlayerCraftingSkill() {
        return player.getCraftingSkill();
    }

    public void setPlayerCraftingSkill(int playerCraftingSkill) {
        player.setCraftingSkill(playerCraftingSkill);
    }

    public String getItemName() {
        return this.item.getName();
    }

    public void setItemName(String itemName) {
        this.item.setName(itemName);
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
