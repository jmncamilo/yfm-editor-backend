package com.mystic.yfmeditorbackend.card.infrastructure.out.binary;

import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardMainStatsData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardNameData;
import com.mystic.yfmeditorbackend.shared.yfm.YfmCharsetTable;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

import static com.mystic.yfmeditorbackend.card.infrastructure.out.binary.CardOffsets.INITIAL_CARD_NAME_DATA_BASE_OFFSET;
import static com.mystic.yfmeditorbackend.card.infrastructure.out.binary.CardOffsets.INITIAL_CARD_NAME_POINTER_TABLE_OFFSET;

public final class CardBitCodec {
    public CardBitCodec() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static int calculateMainStatsOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        return CardOffsets.INITIAL_BLOCK_CARD_MAIN_STATS + ((cardNumber - 1) * 4);
    }

    public static CardMainStatsData unpackMainStats(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");

        buffer.order(ByteOrder.LITTLE_ENDIAN);
        int offset = calculateMainStatsOffset(cardNumber);
        int offsetValue = buffer.getInt(offset);

        int atk = (offsetValue & 0x1FF) * 10;
        int dfd = (offsetValue >>> 0x09 & 0x1FF) * 10;
        int secondaryGuardianStar = offsetValue >>> 0x12 & 0x0F;
        int primaryGuardianStar = offsetValue >>> 0x16 & 0x0F;
        int cardType = offsetValue >>> 0x1A & 0x1F;

        return new CardMainStatsData(atk, dfd, secondaryGuardianStar, primaryGuardianStar, cardType);
    }

    private static int calculateCardNameOffset(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        short offset = buffer.getShort(INITIAL_CARD_NAME_POINTER_TABLE_OFFSET + ((cardNumber - 1) * 2));
        int offsetUnsigned = Short.toUnsignedInt(offset);

        return INITIAL_CARD_NAME_DATA_BASE_OFFSET + offsetUnsigned;
    }

    public static CardNameData unpackName(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        int finalOffset = calculateCardNameOffset(buffer, cardNumber);
        buffer.position(finalOffset);

        StringBuilder nameCardBuilder = new StringBuilder();
        int bytesCounter = 0;

        while (buffer.hasRemaining()) {
            byte currentByteRead = buffer.get();

            if (currentByteRead == (byte) 0xFF) {
                break;
            }

            nameCardBuilder.append(YfmCharsetTable.decodeChar(currentByteRead));
            bytesCounter++;
        }

        return new CardNameData(nameCardBuilder.toString(), bytesCounter);
    }

}
