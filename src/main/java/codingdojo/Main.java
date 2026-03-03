package codingdojo;

import static codingdojo.HeroQuest.itemApplyEffectToPlayer;
import static codingdojo.HeroQuest.itemReduceByUsage;
import static codingdojo.HeroQuest.itemRepair;
import static codingdojo.HeroQuest.itemToString;
import static codingdojo.HeroQuest.playerToString;

public class Main {

    public static void main(String[] args) {
        Player player = new Player();
        player.setName("Conan");
        player.setHealth(100);
        player.setStrength(20);
        player.setMagic(10);
        player.setCraftingSkill(10);

        Item item = new Item();
        item.setName("Amulet of Strength");
        item.setKind("Strength");
        item.setPower(10);

        QuestData questData = new QuestData(player, item);

        String result = playerToString(questData.getPlayerName(),
                questData.getPlayerHealth(), questData.getPlayerStrength(), questData.getPlayerMagic(), questData.getPlayerCraftingSkill());
        System.out.printf("Player at begin\n%s\n", result);

        result = itemToString(questData.getItemName(), questData.getItemKind(), questData.getItemPower());
        System.out.printf("Player found an item\n%s\n", result);

        itemApplyEffectToPlayer(questData);
        itemReduceByUsage(questData);

        result = HeroQuest.playerToString(questData.getPlayerName(),
                questData.getPlayerHealth(), questData.getPlayerStrength(), questData.getPlayerMagic(), questData.getPlayerCraftingSkill());
        System.out.printf("Player now\n%s\n", result);

        result = itemToString(questData.getItemName(), questData.getItemKind(), questData.getItemPower());
        System.out.printf("Item now\n%s\n", result);

        System.out.printf("Player tries to repair item...\n");
        itemRepair(questData);
        result = itemToString(questData.getItemName(), questData.getItemKind(), questData.getItemPower());
        System.out.printf("Item now\n%s\n", result);
    }
}
