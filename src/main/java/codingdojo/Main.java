package codingdojo;

public class Main {

    public static void main(String[] args) {
        Player player = Player.builder()
                .name("Conan")
                .health(100)
                .strength(20)
                .magic(10)
                .craftingSkill(10)
                .build();

        Item item = new Item();
        item.setName("Amulet of Strength");
        item.setKind("Strength");
        item.setPower(10);

        QuestData questData = new QuestData(player, item);

        String result = player.toString();
        System.out.printf("Player at begin\n%s\n", result);

        result = item.toString();
        System.out.printf("Player found an item\n%s\n", result);

        questData.applyEffectToPlayer();
        questData.reduceItemByUsage();

        result = player.toString();
        System.out.printf("Player now\n%s\n", result);

        result = item.toString();
        System.out.printf("Item now\n%s\n", result);

        System.out.printf("Player tries to repair item...\n");
        questData.repairItem();
        result = item.toString();
        System.out.printf("Item now\n%s\n", result);
    }
}
