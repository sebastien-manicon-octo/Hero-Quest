package codingdojo;

public class QuestData {
    private Player player = new Player();
    private String playerName;

    private Item item = new Item();

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        player.setName(playerName);
        this.playerName = playerName;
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
