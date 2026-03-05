package codingdojo;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public enum ItemEnum {
    Junk((p, i) -> {}),
    Health(Player::increaseHealth),
    Strength(Player::increaseStrength),
    Magic(Player::increaseMagic),;

    private BiConsumer<Player, Integer> applyEffect;

    ItemEnum(BiConsumer<Player, Integer> applyEffect) {
        this.applyEffect = applyEffect;
    }

    public void applyEffect(Player player, int amount) {
        this.applyEffect.accept(player, amount);
    }
}
