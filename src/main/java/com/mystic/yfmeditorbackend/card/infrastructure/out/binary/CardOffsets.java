package com.mystic.yfmeditorbackend.card.infrastructure.out.binary;

public final class CardOffsets {
    private CardOffsets() {
    }

    // SLUS_014
    public static final int INITIAL_BLOCK_CARD_MAIN_STATS = 0x1C4A44;

    public static final int INITIAL_CARD_NAME_POINTER_TABLE = 0x1C6002;
    public static final int INITIAL_CARD_NAME_DATA_BASE = 0x1C0800;

    public static final int INITIAL_BLOCK_CARD_SECONDARY_STATS = 0x1C5B33;

    public static final int INITIAL_CARD_DESCRIPTION_POINTER_TABLE = 0x1B0A02;
    public static final int INITIAL_CARD_DESCRIPTION_DATA_BASE = 0x1B0800;

    // WA_MRG
    public static final int INITIAL_DUPLICATED_SMALL_CARD_ART = 0x0000;
    public static final int RELATIVE_DUPLICATED_SMALL_CARD_ART_PALETTE = 0x0500;
    public static final int BLOCK_SIZE_DUPLICATED_SMALL_CARD_ART = 0x0800; // Duplicated card thumbnails stored in independent 0x800-byte blocks

    public static final int INITIAL_CARD_RESOURCE_OFFSET = 0x169000;
    public static final int RELATIVE_POSITION_BIG_CARD_ART = 0x0000;
    public static final int RELATIVE_POSITION_BIG_CARD_ART_PALETTE = 0x2640;
    public static final int RELATIVE_POSITION_CARD_NAME = 0x2840;
    public static final int RELATIVE_POSITION_SMALL_CARD_ART = 0x2AE0;
    public static final int RELATIVE_POSITION_SMALL_CARD_ART_PALETTE = 0x2FE0;
    public static final int CARD_RESOURCE_SIZE = 0x3800;

    public static final int INITIAL_BLOCK_CARD_PASSWORD_AND_COST = 0xFB9808;
}
