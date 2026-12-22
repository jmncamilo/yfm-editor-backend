package com.mystic.yfmeditorbackend.shared.yfm;

public class YfmCharsetTable {
    private static final char[] YFM_CHARSET_TABLE = new char[0xFF];

    static {
        YFM_CHARSET_TABLE[0x00] = ' ';
        YFM_CHARSET_TABLE[0x01] = 'e';
        YFM_CHARSET_TABLE[0x02] = 't';
        YFM_CHARSET_TABLE[0x03] = 'a';
        YFM_CHARSET_TABLE[0x04] = 'o';
        YFM_CHARSET_TABLE[0x05] = 'i';
        YFM_CHARSET_TABLE[0x06] = 'n';
        YFM_CHARSET_TABLE[0x07] = 's';
        YFM_CHARSET_TABLE[0x08] = 'r';
        YFM_CHARSET_TABLE[0x09] = 'h';
        YFM_CHARSET_TABLE[0x0A] = 'l';
        YFM_CHARSET_TABLE[0x0B] = '.';
        YFM_CHARSET_TABLE[0x0C] = 'd';
        YFM_CHARSET_TABLE[0x0D] = 'u';
        YFM_CHARSET_TABLE[0x0E] = 'm';
        YFM_CHARSET_TABLE[0x0F] = 'c';
        YFM_CHARSET_TABLE[0x10] = 'g';
        YFM_CHARSET_TABLE[0x11] = 'y';
        YFM_CHARSET_TABLE[0x12] = 'w';
        YFM_CHARSET_TABLE[0x13] = 'f';
        YFM_CHARSET_TABLE[0x14] = 'p';
        YFM_CHARSET_TABLE[0x15] = 'b';
        YFM_CHARSET_TABLE[0x16] = 'k';
        YFM_CHARSET_TABLE[0x17] = '!';
        YFM_CHARSET_TABLE[0x18] = 'A';
        YFM_CHARSET_TABLE[0x19] = 'v';
        YFM_CHARSET_TABLE[0x1A] = 'I';
        YFM_CHARSET_TABLE[0x1B] = '\'';
        YFM_CHARSET_TABLE[0x1C] = 'T';
        YFM_CHARSET_TABLE[0x1D] = 'S';
        YFM_CHARSET_TABLE[0x1E] = 'M';
        YFM_CHARSET_TABLE[0x1F] = ',';
        YFM_CHARSET_TABLE[0x20] = 'D';
        YFM_CHARSET_TABLE[0x21] = 'O';
        YFM_CHARSET_TABLE[0x22] = 'W';
        YFM_CHARSET_TABLE[0x23] = 'H';
        YFM_CHARSET_TABLE[0x24] = 'Y';
        YFM_CHARSET_TABLE[0x25] = 'E';
        YFM_CHARSET_TABLE[0x26] = 'R';
        YFM_CHARSET_TABLE[0x27] = '<';
        YFM_CHARSET_TABLE[0x28] = '>';
        YFM_CHARSET_TABLE[0x29] = 'G';
        YFM_CHARSET_TABLE[0x2A] = 'L';
        YFM_CHARSET_TABLE[0x2B] = 'C';
        YFM_CHARSET_TABLE[0x2C] = 'N';
        YFM_CHARSET_TABLE[0x2D] = 'B';
        YFM_CHARSET_TABLE[0x2E] = '?';
        YFM_CHARSET_TABLE[0x2F] = 'P';
        YFM_CHARSET_TABLE[0x30] = '-';
        YFM_CHARSET_TABLE[0x31] = 'F';
        YFM_CHARSET_TABLE[0x32] = 'z';
        YFM_CHARSET_TABLE[0x33] = 'K';
        YFM_CHARSET_TABLE[0x34] = 'j';
        YFM_CHARSET_TABLE[0x35] = 'U';
        YFM_CHARSET_TABLE[0x36] = 'x';
        YFM_CHARSET_TABLE[0x37] = 'q';
        YFM_CHARSET_TABLE[0x38] = '0';
        YFM_CHARSET_TABLE[0x39] = 'V';
        YFM_CHARSET_TABLE[0x3A] = '2';
        YFM_CHARSET_TABLE[0x3B] = 'J';
        YFM_CHARSET_TABLE[0x3C] = '#';
        YFM_CHARSET_TABLE[0x3D] = '1';
        YFM_CHARSET_TABLE[0x3E] = 'Q';
        YFM_CHARSET_TABLE[0x3F] = 'Z';
        YFM_CHARSET_TABLE[0x40] = '"';
        YFM_CHARSET_TABLE[0x41] = '3';
        YFM_CHARSET_TABLE[0x42] = '5';
        YFM_CHARSET_TABLE[0x43] = '&';
        YFM_CHARSET_TABLE[0x44] = '/';
        YFM_CHARSET_TABLE[0x45] = '7';
        YFM_CHARSET_TABLE[0x46] = 'X';
        YFM_CHARSET_TABLE[0x48] = ':';
        YFM_CHARSET_TABLE[0x4A] = '4';
        YFM_CHARSET_TABLE[0x4B] = ')';
        YFM_CHARSET_TABLE[0x4C] = '(';
        YFM_CHARSET_TABLE[0x4E] = '6';
        YFM_CHARSET_TABLE[0x4F] = '$';
        YFM_CHARSET_TABLE[0x50] = '*';
        YFM_CHARSET_TABLE[0x51] = '>';
        YFM_CHARSET_TABLE[0x54] = '<';
        YFM_CHARSET_TABLE[0x55] = 'a';
        YFM_CHARSET_TABLE[0x56] = '+';
        YFM_CHARSET_TABLE[0x57] = '8';
        YFM_CHARSET_TABLE[0x59] = '9';
        YFM_CHARSET_TABLE[0x5B] = '%';
        YFM_CHARSET_TABLE[0xFE] = '\n';
    }

    private YfmCharsetTable(){
    }

    public static char decodeChar(byte value) {
        int index = value & 0xFF;
        return YFM_CHARSET_TABLE[index];
    }

    public static int encodeChar(char value) {
        for (int i = 0; i < YFM_CHARSET_TABLE.length; i++) {
            char tableChar = YFM_CHARSET_TABLE[i];
            if (tableChar != '\0' && tableChar == value) {
                return i;
            }
        }
        return -1;
    }
}
