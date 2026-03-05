package codingdojo;

public class Player {
    private String name;
    private int health;
    private int strength;
    private int magic;
    private int craftingSkill;

    public static PlayerBuilder builder() {
        return new PlayerBuilder();
    }

    public static PlayerBuilder copyBuilder(Player player) {
        return new PlayerBuilder()
                .name(player.name)
                .health(player.health)
                .strength(player.strength)
                .magic(player.magic)
                .craftingSkill(player.craftingSkill);
    }

    private Player(String name, int health, int strength, int magic, int craftingSkill) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.magic = magic;
        this.craftingSkill = craftingSkill;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getStrength() {
        return strength;
    }

    public int getMagic() {
        return magic;
    }

    public int getCraftingSkill() {
        return craftingSkill;
    }

    void increaseHealth(int health) {
        this.health += health;
    }

    void increaseMagic(int magic) {
        this.magic += magic;
    }

    void increaseStrength(int strength) {
        this.strength += strength;
    }

    boolean fallsDown() {
        if (strength < 5) {
            this.health = health - 10;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%s's Attributes:\nHealth: %d\nStrength: %d\nMagic: %d\nCrafting Skill: %d\n",
                name, health, strength, magic, craftingSkill);

    }

    public static class PlayerBuilder {
        private String name = "";
        private int health = 0;
        private int strength = 0;
        private int magic = 0;
        private int craftingSkill;

        private  PlayerBuilder() {}

        public PlayerBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PlayerBuilder health(int health) {
            this.health = health;
            return this;
        }

        public PlayerBuilder strength(int strength) {
            this.strength = strength;
            return this;
        }

        public PlayerBuilder magic(int magic) {
            this.magic = magic;
            return this;
        }

        public PlayerBuilder craftingSkill(int craftingSkill) {
            this.craftingSkill = craftingSkill;
            return this;
        }

        public Player build() {
            return new Player(name, health, strength, magic, craftingSkill);
        }
    }
}
