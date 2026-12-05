package com.mystic.yfmeditorbackend.card.domain.enums;

public enum CardAttribute {
    LIGHT(0x00),
    DARK(0x01),
    EARTH(0x02),
    WATER(0x03),
    FIRE(0x04),
    WIND(0x05),
    SPELL(0x06),
    TRAP(0x07);

    private final int code;

    CardAttribute(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

     public static CardAttribute fromCode(int code) {
        for (CardAttribute attribute: values()) {
            if (attribute.code == code) return attribute;
        }
        throw new IllegalArgumentException("This code is not valid: " + code);
     }

}
