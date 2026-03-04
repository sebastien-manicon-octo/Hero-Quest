package codingdojo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HeroQuestTest {

    private QuestData questData;
    private Player player;
    private Item item;


    @BeforeEach
    void SetUp() {
        player = Player.builder()
                .name("Conan")
                .health(100)
                .strength(20)
                .magic(10)
                .craftingSkill(10)
                .build();

        item = new Item();
        item.setName("Amulet of Strength");
        item.setKind("Strength");
        item.setPower(10);

        questData = new QuestData(player, item);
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

        questData = new QuestData(player, item);
        questData.fallsDownPlayer();
        assertEquals(90, questData.getPlayerHealth());
    }

    @Test
    void playerFallsDownNoDamage() {
        questData.fallsDownPlayer();
        assertEquals(100, questData.getPlayerHealth());
    }

    @Test
    void itemToString() {
        var result = item.toString();
        var expected = "Item: Amulet of Strength\nKind: Strength\nPower: 10\n";
        assertEquals(expected, result);
    }

    @Test
    void itemReduceByUsage() {
        questData.reduceItemByUsage();
        assertEquals(5, questData.getItemPower());
    }

    @Test
    void itemReduceByUsageToJunk() {
        item.setPower(1);
        questData.reduceItemByUsage();
        assertEquals(0, questData.getItemPower());
        assertEquals("Junk", questData.getItemKind());
    }

    @Test
    void itemApplyEffectToPlayer() {
        questData.applyEffectToPlayer();
        assertEquals(30, questData.getPlayerStrength());
    }

    @Test
    void itemApplyEffectToPlayerJunk() {
        item.setKind("Junk");
        questData.applyEffectToPlayer();
        assertEquals(20, questData.getPlayerStrength());
    }

    @Test
    void itemApplyEffectToPlayerHealth() {
        item.setKind("Health");
        questData.applyEffectToPlayer();
        assertEquals(110, questData.getPlayerHealth());
    }

    @Test
    void itemApplyEffectToPlayerMagic() {
        item.setKind("Magic");
        questData.applyEffectToPlayer();
        assertEquals(20, questData.getPlayerMagic());
    }


    @Test
    void itemRepair() {
        questData.repairItem();
        assertEquals(26, questData.getItemPower());
    }
}
