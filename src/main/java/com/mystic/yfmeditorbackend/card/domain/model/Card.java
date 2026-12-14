package com.mystic.yfmeditorbackend.card.domain.model;

import com.mystic.yfmeditorbackend.card.domain.enums.CardAttribute;
import com.mystic.yfmeditorbackend.card.domain.enums.CardGuardianStar;
import com.mystic.yfmeditorbackend.card.domain.enums.CardType;

import java.util.Objects;

public final class Card {
    private final int id; 
    private final String name; 
    private final CardType type; 
    private final CardAttribute attribute;
    private final int atk;
    private final int dfd;
    private final int level;
    private final CardGuardianStar primaryGuardianStar;
    private final CardGuardianStar secondaryGuardianStar;
    private final String password;
    private final int starchipCost;
    private final String description; 
    private final byte[] bigArtwork; 
    private final byte[] smallArtwork;

    private Card(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.type = builder.type;
        this.attribute = builder.attribute;
        this.atk = builder.atk;
        this.dfd = builder.dfd;
        this.level = builder.level;
        this.primaryGuardianStar = builder.primaryGuardianStar;
        this.secondaryGuardianStar = builder.secondaryGuardianStar;
        this.password = builder.password;
        this.starchipCost = builder.starchipCost;
        this.description = builder.description;
        this.bigArtwork = builder.bigArtwork;
        this.smallArtwork = builder.smallArtwork;
    }

    public static class Builder {
        // Minimum required
        private final int id;
        private final String name;
        private final CardType type;
        private final String description;
        private final byte[] bigArtwork;
        private final byte[] smallArtwork;
        private final CardAttribute attribute;

        // Additional attributes
        private int atk;
        private int dfd;
        private int level;
        private CardGuardianStar primaryGuardianStar;
        private CardGuardianStar secondaryGuardianStar;
        private String password;
        private int starchipCost;

        public Builder(int id, String name, CardType type, String description, byte[] bigArtwork, byte[] smallArtwork, CardAttribute attribute) {
            if (id <= 0) {
                throw new IllegalArgumentException("Card ID must be positive!");
            }
            this.id = id;

            this.name = Objects.requireNonNull(name, "Name cannot be null!");
            this.type = Objects.requireNonNull(type, "Type cannot be null!");
            this.description = Objects.requireNonNull(description, "Description cannot be null!");

            Objects.requireNonNull(bigArtwork, "Big card image cannot be null!");
            Objects.requireNonNull(smallArtwork, "Small card image cannot be null!");
            if (bigArtwork.length == 0 || smallArtwork.length == 0) {
                throw new IllegalArgumentException("Card images cannot be empty!");
            }
            this.bigArtwork = bigArtwork;
            this.smallArtwork = smallArtwork;

            this.attribute = Objects.requireNonNull(attribute, "Attribute cannot be null!");
        }

        public Builder atk(int atk) {
            if (atk < 0 || atk > 5110) throw new IllegalArgumentException("ATK must be between 0 and 5110!");
            this.atk = atk;
            return this;
        }

        public Builder dfd(int dfd) {
            if (dfd < 0 || dfd > 5110) throw new IllegalArgumentException("DFD must be between 0 and 5110!");
            this.dfd = dfd;
            return this;
        }

        public Builder level(int level) {
            if (level < 1 || level > 12) throw new IllegalArgumentException("Level star must be between 1 and 12!");
            this.level = level;
            return this;
        }

        public Builder primaryGuardianStar(CardGuardianStar primaryGuardianStar) {
            this.primaryGuardianStar = primaryGuardianStar;
            return this;
        }

        public Builder secondaryGuardianStar(CardGuardianStar secondaryGuardianStar) {
            this.secondaryGuardianStar = secondaryGuardianStar;
            return this;
        }

        public Builder password(String password) {
            if (password == null || !password.matches("(?=.*[1-9])[0-9]{8}")) {
                throw new IllegalArgumentException("Password must be an 8-digit number between 00000001 and 99999999!");
            }
            this.password = password;
            return this;
        }

        public Builder starchipCost(int starchipCost) {
            if (starchipCost < 0 || starchipCost > 999999) throw new IllegalArgumentException("Starchip cost must be between 0 and 999999!");
            this.starchipCost = starchipCost;
            return this;
        }

        public Card build() {
            // TODO: verify atk, dfd and level restrictions by card type against the original game
            return new Card(this);
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CardType getType() {
        return type;
    }

    public CardAttribute getAttribute() {
        return attribute;
    }

    public int getAtk() {
        return atk;
    }

    public int getDfd() {
        return dfd;
    }

    public int getLevel() {
        return level;
    }

    public CardGuardianStar getPrimaryGuardianStar() {
        return primaryGuardianStar;
    }

    public CardGuardianStar getSecondaryGuardianStar() {
        return secondaryGuardianStar;
    }

    public String getPassword() {
        return password;
    }

    public int getStarchipCost() {
        return starchipCost;
    }

    public String getDescription() {
        return description;
    }

    public byte[] getBigArtwork() {
        return bigArtwork;
    }

    public byte[] getSmallArtwork() {
        return smallArtwork;
    }
}