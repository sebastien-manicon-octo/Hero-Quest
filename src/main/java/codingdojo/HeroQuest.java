package codingdojo;

public class HeroQuest {

    public static void playerFallsDown(QuestData questData) {
        questData.fallsDownPlayer();
    }

    public static void itemReduceByUsage(QuestData questData) {
        questData.reduceItemByUsage();
    }

    public static void itemApplyEffectToPlayer(QuestData data) {
        data.applyEffectToPlayer();
    }

    public static void itemRepair(QuestData questData) {
        questData.repairItem();
    }

}