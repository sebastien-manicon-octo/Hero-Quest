package codingdojo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HeroQuestTest {
    private Player player;

    @BeforeEach
    void SetUp() {
        player = Player.builder()
                .name("Conan")
                .health(100)
                .strength(20)
                .magic(10)
                .craftingSkill(10)
                .build();
    }

    @Test
    void playerToString() {
        var result = player.toString();

        var expected = "Conan's Attributes:\nHealth: 100\nStrength: 20\nMagic: " +
                "10\nCrafting " +
                "Skill: 10\n";

        assertEquals(expected, result);
    }

    @Test
    void playerFallsDown() {
        player = Player.copyBuilder(player)
                .strength(3)
                .build();

        Item item = new Item("Amulet of Strength", "Strength", 10);
        QuestData questData = new QuestData(player, item);
        questData.fallsDownPlayer();
        assertEquals(90, questData.getPlayerHealth());
    }

    @Test
    void playerFallsDownNoDamage() {
        Item item = new Item("Amulet of Strength", "Strength", 10);
        QuestData questData = new QuestData(player, item);
        questData.fallsDownPlayer();
        assertEquals(100, questData.getPlayerHealth());
    }

    @Test
    void itemToString() {
        Item item = new Item("Amulet of Strength", "Strength", 10);
        var result = item.toString();
        var expected = "Item: Amulet of Strength\nKind: Strength\nPower: 10\n";
        assertEquals(expected, result);
    }

    @Test
    void itemReduceByUsage() {
        Item item = new Item("Amulet of Strength", "Strength", 10);
        QuestData questData = new QuestData(player, item);

        questData.reduceItemByUsage();
        assertEquals(5, questData.getItemPower());
    }

    @Test
    void itemReduceByUsageToJunk() {
        Item item = new Item("Amulet of Strength", "Strength", 10);
        item = new Item("Amulet of Junk", "Junk", 1);
        QuestData questData = new QuestData(player, item);

        questData.reduceItemByUsage();
        assertEquals(0, questData.getItemPower());
        assertEquals("Junk", questData.getItemKind());
    }

    @Test
    void itemApplyEffectToPlayer() {
        Item item = new Item("Amulet of Strength", "Strength", 10);
        QuestData questData = new QuestData(player, item);

        questData.applyEffectToPlayer();
        assertEquals(30, questData.getPlayerStrength());
    }

    @Test
    void itemApplyEffectToPlayerJunk() {
        Item item = new Item("Amulet of Junk", "Junk", 10);
        QuestData questData = new QuestData(player, item);
        questData.applyEffectToPlayer();
        assertEquals(20, questData.getPlayerStrength());
    }

    @Test
    void itemApplyEffectToPlayerHealth() {
        Item item = new Item("Amulet of Health", "Health", 10);
        QuestData questData = new QuestData(player, item);

        questData.applyEffectToPlayer();
        assertEquals(110, questData.getPlayerHealth());
    }

    @Test
    void itemApplyEffectToPlayerMagic() {
        Item item = new Item("Amulet of Magic", "Magic", 10);
        QuestData questData = new QuestData(player, item);

        questData.applyEffectToPlayer();
        assertEquals(20, questData.getPlayerMagic());
    }


    @Test
    void itemRepair() {
        Item item = new Item("Amulet of Strength", "Strength", 10);
        QuestData questData = new QuestData(player, item);

        questData.repairItem();
        assertEquals(26, questData.getItemPower());
    }
}
