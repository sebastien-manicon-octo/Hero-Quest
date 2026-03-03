package codingdojo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HeroQuestTest {

    private QuestData questData;

    @BeforeEach
    void SetUp() {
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

        questData = new QuestData(player, item);
    }

    @Test
    void playerToString() {
        var result = HeroQuest.playerToString(questData.getPlayerName(),
                questData.getPlayerHealth(), questData.getPlayerStrength(), questData.getPlayerMagic(), questData.getPlayerCraftingSkill());

        var expected = "Conan's Attributes:\nHealth: 100\nStrength: 20\nMagic: " +
                "10\nCrafting " +
                "Skill: 10\n";

        assertEquals(expected, result);
    }

    @Test
    void playerFallsDown() {
        questData.setPlayerStrength(3);
        HeroQuest.playerFallsDown(questData);
        assertEquals(90, questData.getPlayerHealth());
    }

    @Test
    void playerFallsDownNoDamage() {
        HeroQuest.playerFallsDown(questData);
        assertEquals(100, questData.getPlayerHealth());
    }

    @Test
    void itemToString() {
        var result = HeroQuest.itemToString(questData.getItemName(), questData.getItemKind(), questData.getItemPower());
        var expected = "Item: Amulet of Strength\nKind: Strength\nPower: 10\n";
        assertEquals(expected, result);
    }

    @Test
    void itemReduceByUsage() {
        HeroQuest.itemReduceByUsage(questData);
        assertEquals(5, questData.getItemPower());
    }

    @Test
    void itemReduceByUsageToJunk() {
        questData.setItemPower(1);
        HeroQuest.itemReduceByUsage(questData);
        assertEquals(0, questData.getItemPower());
        assertEquals("Junk", questData.getItemKind());
    }

    @Test
    void itemApplyEffectToPlayer() {
        HeroQuest.itemApplyEffectToPlayer(questData);
        assertEquals(30, questData.getPlayerStrength());
    }

    @Test
    void itemApplyEffectToPlayerJunk() {
        questData.setItemKind("Junk");
        HeroQuest.itemApplyEffectToPlayer(questData);
        assertEquals(20, questData.getPlayerStrength());
    }

    @Test
    void itemApplyEffectToPlayerHealth() {
        questData.setItemKind("Health");
        HeroQuest.itemApplyEffectToPlayer(questData);
        assertEquals(110, questData.getPlayerHealth());
    }

    @Test
    void itemApplyEffectToPlayerMagic() {
        questData.setItemKind("Magic");
        HeroQuest.itemApplyEffectToPlayer(questData);
        assertEquals(20, questData.getPlayerMagic());
    }


    @Test
    void itemRepair() {
        HeroQuest.itemRepair(questData);
        assertEquals(26, questData.getItemPower());
    }
}
