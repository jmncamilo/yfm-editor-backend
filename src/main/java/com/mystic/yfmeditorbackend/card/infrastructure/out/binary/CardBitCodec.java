package com.mystic.yfmeditorbackend.card.infrastructure.out.binary;

import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardMainStatsData;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class CardBitCodec {
    public CardBitCodec() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static CardMainStatsData unpackMainStats(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");

        buffer.order(ByteOrder.LITTLE_ENDIAN);
        int offset = CardOffsets.INITIAL_BLOCK_CARD_MAIN_STATS + ((cardNumber - 1) * 4);
        int offsetValue = buffer.getInt(offset);

        int atk = (offsetValue & 0x1FF) * 10;
        int dfd = (offsetValue >>> 0x09 & 0x1FF) * 10;
        int secondaryGuardianStar = offsetValue >>> 0x12 & 0x0F;
        int primaryGuardianStar = offsetValue >>> 0x16 & 0x0F;
        int cardType = offsetValue >>> 0x1A & 0x1F;

        return new CardMainStatsData(atk, dfd, secondaryGuardianStar, primaryGuardianStar, cardType);
    }
}
