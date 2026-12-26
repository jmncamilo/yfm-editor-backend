package com.mystic.yfmeditorbackend.card.infrastructure.out.binary;

import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardMainStatsData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardPasswordCostData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardSecondaryStatsData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardTextData;
import com.mystic.yfmeditorbackend.shared.yfm.YfmCharsetTable;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.awt.image.Raster;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

import static com.mystic.yfmeditorbackend.card.infrastructure.out.binary.CardOffsets.*;

public final class CardBitCodec {
    private CardBitCodec() {
        throw new UnsupportedOperationException("Utility class");
    }

    // =========== Card main stats ===========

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

    public static int packMainStats(int atk, int dfd, int primaryGuardianStar, int secondaryGuardianStar, int cardType) {
        if (atk < 0 || atk > 5110 || atk % 10 != 0) throw new IllegalArgumentException("ATK must be a multiple of 10 from 0 to 5110!");

        if (dfd < 0 || dfd > 5110 || dfd % 10 != 0) throw new IllegalArgumentException("DEF must be a multiple of 10 from 0 to 5110!");

        if (secondaryGuardianStar < 0 || secondaryGuardianStar > 10) throw new IllegalArgumentException("Secondary guardian star must be from 0 to 10!");

        if (primaryGuardianStar < 0 || primaryGuardianStar > 10) throw new IllegalArgumentException("Primary guardian star must be from 0 to 10!");

        if (cardType < 0 || cardType > 23) throw new IllegalArgumentException("Card type must be from 0 to 23!");

        return (atk / 10) | ((dfd / 10) << 9) | (secondaryGuardianStar << 18) | (primaryGuardianStar << 22) | (cardType << 26);
    }

    // =========== Card name ===========

    public static int calculateCardNameOffset(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        short offset = buffer.getShort(INITIAL_CARD_NAME_POINTER_TABLE + ((cardNumber - 1) * 2));
        int offsetUnsigned = Short.toUnsignedInt(offset);

        return INITIAL_CARD_NAME_DATA_BASE + offsetUnsigned;
    }

    public static CardTextData unpackName(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        int offset = calculateCardNameOffset(buffer, cardNumber);
        buffer.position(offset);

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

        return new CardTextData(nameCardBuilder.toString(), bytesCounter);
    }

    public static byte[] packText(String cardText) {
        if (cardText == null || cardText.isEmpty()) throw new IllegalArgumentException("Card text cannot be empty!");

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        for (int i = 0; i < cardText.length(); i++) {
            char character = cardText.charAt(i);
            int charCode = YfmCharsetTable.encodeChar(character);

            if (charCode == -1) throw new IllegalArgumentException("Character is not supported by the YFM charset table!");

            output.write(charCode);
        }

        return output.toByteArray();
    }

    public static byte[] packName(String cardName) {
        return packText(cardName);
    }

    // =========== Card secondary stats ===========

    public static int calculateSecondaryCardStatsOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        return INITIAL_BLOCK_CARD_SECONDARY_STATS + (cardNumber - 1);
    }

    public static CardSecondaryStatsData unpackSecondaryStats(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        int offset = calculateSecondaryCardStatsOffset(cardNumber);
        int offsetValue = buffer.get(offset) & 0xFF;

        int levelCard = offsetValue & 0x0F;
        int attributeCard = (offsetValue >>> 4) & 0x0F;

        return new CardSecondaryStatsData(levelCard, attributeCard);
    }

    public static byte packSecondaryStats(int levelCard, int attributeCard) {
        if (levelCard < 0 || levelCard > 12) throw new IllegalArgumentException("Level card must be between 0 and 12!");

        if (attributeCard < 0 || attributeCard > 7) throw new IllegalArgumentException("Attribute card must be between 0 and 7!");

        return (byte) ((attributeCard << 4) | levelCard);
    }

    // =========== Card description ===========

    public static int calculateCardDescriptionOffset(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        short offset = buffer.getShort(INITIAL_CARD_DESCRIPTION_POINTER_TABLE + (cardNumber - 1) * 2);
        int offsetUnsigned = Short.toUnsignedInt(offset);

        return INITIAL_CARD_DESCRIPTION_DATA_BASE + offsetUnsigned;
    }

    public static CardTextData unpackDescription(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        int offset = calculateCardDescriptionOffset(buffer, cardNumber);
        buffer.position(offset);

        StringBuilder descriptionCardBuilder = new StringBuilder();
        int bytesCounter = 0;
        while (buffer.hasRemaining()) {
            byte currentByteRead = buffer.get();
            if (currentByteRead == (byte) 0xFF) {
                break;
            }
            descriptionCardBuilder.append(YfmCharsetTable.decodeChar(currentByteRead));
            bytesCounter++;
        }

        return new CardTextData(descriptionCardBuilder.toString(), bytesCounter);
    }

    public static byte[] packDescription(String cardDescription) {
        return packText(cardDescription);
    }

    // =========== Card artworks ===========

    // Calculates the pixel offset of the first card, which marks the start of the resource block used below
    public static int calculateBigCardArtOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        return INITIAL_CARD_RESOURCE_OFFSET + ((cardNumber - 1) * CARD_RESOURCE_SIZE);
    }

    public static int calculateBigCardArtPaletteOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        int offsetBase = calculateBigCardArtOffset(cardNumber);
        return offsetBase + RELATIVE_POSITION_BIG_CARD_ART_PALETTE;
    }

    public static int calculateSmallCardArtOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        int offsetBase = calculateBigCardArtOffset(cardNumber);
        return offsetBase + RELATIVE_POSITION_SMALL_CARD_ART;
    }

    public static int calculateSmallCardArtPaletteOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        int offsetBase = calculateBigCardArtOffset(cardNumber);
        return offsetBase + RELATIVE_POSITION_SMALL_CARD_ART_PALETTE;
    }

    public static int calculateSmallCardArtDuplicatedOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        return INITIAL_DUPLICATED_SMALL_CARD_ART + ((cardNumber - 1) * BLOCK_SIZE_DUPLICATED_SMALL_CARD_ART);
    }

    public static int calculateSmallCardArtPaletteDuplicatedOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        int offsetBase = calculateSmallCardArtDuplicatedOffset(cardNumber);
        return offsetBase + RELATIVE_DUPLICATED_SMALL_CARD_ART_PALETTE;
    }

    public static int calculateCardNameArtOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        int offsetBase = calculateBigCardArtOffset(cardNumber);
        return offsetBase + RELATIVE_POSITION_CARD_NAME;
    }

    public static byte[] yfm8bppIndexedToPng(byte[] pixelBytes, byte[] clutBytes, int width, int height) throws IOException {

        int expectedPixels = width * height;

        if (pixelBytes.length != expectedPixels) throw new IllegalArgumentException("Invalid pixel data size!");

        if (clutBytes.length == 0 || clutBytes.length % 2 != 0) throw new IllegalArgumentException("Invalid CLUT data!");

        int paletteSize = clutBytes.length / 2;

        // Convert PS1 BGR555 palette to RGB
        int[] palette = new int[paletteSize];

        for (int i = 0; i < paletteSize; i++) {

            int low = Byte.toUnsignedInt(clutBytes[i * 2]);
            int high = Byte.toUnsignedInt(clutBytes[i * 2 + 1]);

            int color = low | (high << 8);

            int r5 = color & 0x1F;
            int g5 = (color >> 5) & 0x1F;
            int b5 = (color >> 10) & 0x1F;

            int r = (r5 << 3) | (r5 >> 2);
            int g = (g5 << 3) | (g5 >> 2);
            int b = (b5 << 3) | (b5 >> 2);

            int alpha = 255;

            palette[i] = (alpha << 24) | (r << 16) | (g << 8) | b;
        }

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        // Map each pixel index to its corresponding CLUT color
        for (int i = 0; i < pixelBytes.length; i++) {

            int paletteIndex = Byte.toUnsignedInt(pixelBytes[i]);

            if (paletteIndex >= paletteSize) throw new IllegalArgumentException("Pixel index exceeds CLUT size!");

            int x = i % width;
            int y = i / width;

            image.setRGB(x, y, palette[paletteIndex]);
        }

        // Encode image as PNG
        try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {

            ImageIO.write(image, "PNG", output);

            return output.toByteArray();
        }
    }

    public static byte[] indexedPngToYfm8bpp(byte[] sourcePng, int width, int height, int paletteSize) throws IOException {

        // Validate arguments
        if (sourcePng == null || sourcePng.length == 0) throw new IllegalArgumentException("Invalid source PNG!");

        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Invalid image dimensions!");

        if (paletteSize != 64 && paletteSize != 256) throw new IllegalArgumentException("Palette size must be 64 or 256!");

        // Read PNG
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(sourcePng));

        if (image == null) throw new IllegalArgumentException("Invalid PNG image!");

        // Validate dimensions
        if (image.getWidth() != width || image.getHeight() != height) {
            throw new IllegalArgumentException("PNG dimensions do not match!");
        }

        // Ensure the image is an indexed PNG
        if (!(image.getColorModel() instanceof IndexColorModel colorModel)) {
            throw new IllegalArgumentException("PNG must be indexed!");
        }

        // Validate palette
        int actualPaletteSize = colorModel.getMapSize();

        if (actualPaletteSize > paletteSize) {
            throw new IllegalArgumentException("PNG palette exceeds the requested palette size!");
        }

        if (colorModel.getPixelSize() > 8) {
            throw new IllegalArgumentException("PNG indexed color depth must not exceed 8 bits!");
        }

        // Validate palette opacity
        for (int i = 0; i < actualPaletteSize; i++) {
            if (colorModel.getAlpha(i) != 255) {
                throw new IllegalArgumentException("Transparent or semi-transparent palette entry found at index: " + i);
            }
        }

        // Calculate output buffer size
        int pixelCount = Math.multiplyExact(width, height);
        int clutSize = Math.multiplyExact(paletteSize, 2);
        int totalSize = Math.addExact(pixelCount, clutSize);

        byte[] result = new byte[totalSize];

        // Extract pixel indices
        Raster raster = image.getRaster();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int paletteIndex = raster.getSample(x, y, 0);

                if (paletteIndex >= actualPaletteSize) {
                    throw new IllegalArgumentException(
                            "Invalid palette index at pixel (" + x + ", " + y + "): " + paletteIndex
                    );
                }

                result[y * width + x] = (byte) paletteIndex;
            }
        }

        // Convert RGB palette to PS1 BGR555
        for (int i = 0; i < actualPaletteSize; i++) {
            int r = colorModel.getRed(i);
            int g = colorModel.getGreen(i);
            int b = colorModel.getBlue(i);

            int color;

            // PS1 Forbidden Memories: opaque black
            if (r == 0 && g == 0 && b == 0) {
                color = 0x8000;

            } else {
                // Convert RGB 8-bit to RGB 5-bit
                int r5 = (r * 31 + 127) / 255;
                int g5 = (g * 31 + 127) / 255;
                int b5 = (b * 31 + 127) / 255;

                // Pack PS1 BGR555
                color = r5 | (g5 << 5) | (b5 << 10);
            }

            // Write CLUT in little-endian
            int clutOffset = pixelCount + (i * 2);

            result[clutOffset] = (byte) (color & 0xFF);
            result[clutOffset + 1] = (byte) ((color >> 8) & 0xFF);
        }

        return result;
    }

    public static byte[] unpackBigCardArt(ByteBuffer buffer, int cardNumber) throws IOException {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");

        int startPixelOffset = calculateBigCardArtOffset(cardNumber);
        int startClutOffset = calculateBigCardArtPaletteOffset(cardNumber);

        // Pixel bytes
        byte[] pixelBytes = new byte[102 * 96];
        buffer.get(startPixelOffset, pixelBytes);

        // CLUT bytes
        byte[] clutBytes = new byte[512];
        buffer.get(startClutOffset, clutBytes);

        return yfm8bppIndexedToPng(pixelBytes, clutBytes, 102, 96);
    }

    public static byte[] packBigCardArt(byte[] sourcePng) throws IOException {
        return indexedPngToYfm8bpp(sourcePng, 102, 96, 256);
    }

    public static byte[] unpackSmallCardArt(ByteBuffer buffer, int cardNumber) throws IOException {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");

        int startPixelOffset = calculateSmallCardArtOffset(cardNumber);
        int startClutOffset = calculateSmallCardArtPaletteOffset(cardNumber);

        // Pixel bytes
        byte[] pixelBytes = new byte[40 * 32];
        buffer.get(startPixelOffset, pixelBytes);

        // CLUT bytes
        byte[] clutBytes = new byte[128];
        buffer.get(startClutOffset, clutBytes);

        return yfm8bppIndexedToPng(pixelBytes, clutBytes, 40, 32);
    }

    public static byte[] packSmallCardArt(byte[] sourcePng) throws IOException {
        return indexedPngToYfm8bpp(sourcePng, 40, 32, 64);
    }

    // =========== Card password and cost ===========

    public static int calculatePasswordAndCostOffset(int cardNumber) {
        if (cardNumber < 1 || cardNumber > 722) throw new IllegalArgumentException("Card number must be from 1 to 722!");
        return INITIAL_BLOCK_CARD_PASSWORD_AND_COST + ((cardNumber - 1) * 8);
    }

    public static CardPasswordCostData unpackPasswordAndStarchipCost(ByteBuffer buffer, int cardNumber) {
        if (buffer == null) throw new IllegalArgumentException("Buffer cannot be null!");
        buffer.order(ByteOrder.LITTLE_ENDIAN);

        int starchipCostOffset = calculatePasswordAndCostOffset(cardNumber);
        int passwordOffset = starchipCostOffset + 4;

        int starchipCostValue = buffer.getInt(starchipCostOffset);
        String passwordValue = null;

        int passwordBytes = buffer.getInt(passwordOffset);
        if (passwordBytes != 0xFFFFFFFE) {
            // Read reverse BCD
            StringBuilder result = new StringBuilder(8);
            for (int i = 3; i >= 0; i--) {
                int value = Byte.toUnsignedInt(buffer.get(passwordOffset + i));

                result.append((value >> 4) & 0x0F);
                result.append(value & 0x0F);
            }
            passwordValue = result.toString();
        }

        return new CardPasswordCostData(passwordValue, starchipCostValue);
    }

    public static byte[] packPasswordAndStarchipCost(String password, int starchipCost) {
        if (starchipCost < 0 || starchipCost > 999999) throw new IllegalArgumentException("Starchip cost must be between 0 and 999999!");

        if (password == null) {
            return ByteBuffer.allocate(8)
                    .order(ByteOrder.LITTLE_ENDIAN)
                    .putInt(starchipCost)
                    .putInt(0xFFFFFFFE)
                    .array();
        }

        if (!password.matches("[0-9]{8}")) throw new IllegalArgumentException("Password must contain exactly 8 digits (0-9)!");

        ByteBuffer result = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        result.putInt(starchipCost);

        // Encode reverse BCD
        for (int i = 0; i < 4; i++) {
            int first = password.charAt(i * 2) - '0';
            int second = password.charAt(i * 2 + 1) - '0';

            result.put(7 - i, (byte) ((first << 4) | second));
        }

        return result.array();
    }
}
