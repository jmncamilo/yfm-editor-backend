package com.mystic.yfmeditorbackend.card.domain.enums;

public enum CardType {
    DRAGON(0x00),
    SPELLCASTER(0x01),
    ZOMBIE(0x02),
    WARRIOR(0x03),
    BEAST_WARRIOR(0x04),
    BEAST(0x05),
    WINGED_BEAST(0x06),
    FIEND(0x07),
    FAIRY(0x08),
    INSECT(0x09),
    DINOSAUR(0x0A),
    REPTILE(0x0B),
    FISH(0x0C),
    SEA_SERPENT(0x0D),
    MACHINE(0x0E),
    THUNDER(0x0F),
    AQUA(0x10),
    PYRO(0x11),
    ROCK(0x12),
    PLANT(0x13),
    MAGIC(0x14),
    TRAP(0x15),
    RITUAL(0x16),
    EQUIP(0x17);

    private final int code;

    CardType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static CardType fromCode(int code) {
        for (CardType type: values()) {
            if (type.code == code) return type;
        }
        throw new IllegalArgumentException("This code is not valid: " + code);
    }
}
