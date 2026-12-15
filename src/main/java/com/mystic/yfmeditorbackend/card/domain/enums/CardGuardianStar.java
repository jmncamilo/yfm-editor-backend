package com.mystic.yfmeditorbackend.card.domain.enums;

public enum CardGuardianStar {
    NONE(0x00),
    MARS(0x01),
    JUPITER(0x02),
    SATURN(0x03),
    URANUS(0x04),
    PLUTO(0x05),
    NEPTUNE(0x06),
    MERCURY(0x07),
    SUN(0x08),
    MOON(0x09),
    VENUS(0x0A);

    private final int code;

    CardGuardianStar(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static CardGuardianStar fromCode(int code) {
        for (CardGuardianStar guardianStar: values()) {
            if (guardianStar.code == code) return guardianStar;
        }
        throw new IllegalArgumentException("This code is not valid: " + code);
    }
}
