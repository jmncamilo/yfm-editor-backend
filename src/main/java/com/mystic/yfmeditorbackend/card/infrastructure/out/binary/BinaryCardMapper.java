package com.mystic.yfmeditorbackend.card.infrastructure.out.binary;

import com.mystic.yfmeditorbackend.card.domain.enums.CardAttribute;
import com.mystic.yfmeditorbackend.card.domain.enums.CardGuardianStar;
import com.mystic.yfmeditorbackend.card.domain.enums.CardType;
import com.mystic.yfmeditorbackend.card.domain.model.Card;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardMainStatsData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardPasswordCostData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardSecondaryStatsData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardTextData;

public final class BinaryCardMapper {
    private BinaryCardMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static Card toDomainMonsterCard(
            int cardNumber,
            CardMainStatsData cardMainStatsData,
            CardSecondaryStatsData cardSecondaryStatsData,
            CardTextData cardNameData,
            CardTextData cardDescriptionData,
            CardPasswordCostData cardPasswordCostData,
            byte[] bigCardArt,
            byte[] smallCardArt
    ) {
        return new Card
                .Builder(cardNumber, cardNameData.text(), CardType.fromCode(cardMainStatsData.cardType()), cardDescriptionData.text(), bigCardArt, smallCardArt, CardAttribute.fromCode(cardSecondaryStatsData.attribute()))
                .atk(cardMainStatsData.atk())
                .dfd(cardMainStatsData.dfd())
                .level(cardSecondaryStatsData.level())
                .primaryGuardianStar(CardGuardianStar.fromCode(cardMainStatsData.primaryGuardianStar()))
                .secondaryGuardianStar(CardGuardianStar.fromCode(cardMainStatsData.secondaryGuardianStar()))
                .password(cardPasswordCostData.password())
                .starchipCost(cardPasswordCostData.starchipCost())
                .build();
    }

    public static Card toDomainNonMonsterCard(
            int cardNumber,
            CardMainStatsData cardMainStatsData,
            CardSecondaryStatsData cardSecondaryStatsData,
            CardTextData cardNameData,
            CardTextData cardDescriptionData,
            CardPasswordCostData cardPasswordCostData,
            byte[] bigCardArt,
            byte[] smallCardArt
    ) {
        return new Card
                .Builder(cardNumber, cardNameData.text(), CardType.fromCode(cardMainStatsData.cardType()), cardDescriptionData.text(), bigCardArt, smallCardArt, CardAttribute.fromCode(cardSecondaryStatsData.attribute()))
                .password(cardPasswordCostData.password())
                .starchipCost(cardPasswordCostData.starchipCost())
                .build();
    }
}
