package com.mystic.yfmeditorbackend.card.infrastructure.out.binary;

import com.mystic.yfmeditorbackend.card.domain.model.Card;
import com.mystic.yfmeditorbackend.card.domain.port.out.CardRepository;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardMainStatsData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardPasswordCostData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardSecondaryStatsData;
import com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking.CardTextData;
import org.springframework.stereotype.Repository;

import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BinaryCardRepository implements CardRepository {
    @Override
    public Card findById(int id) {
        Path slus014Route = Paths.get("src/main/resources/static/yfm-files/SLUS_014.11");
        Path wamrgRoute = Paths.get("src/main/resources/static/yfm-files/WA_MRG.MRG");

        try (FileChannel slusChannel = FileChannel.open(slus014Route, StandardOpenOption.READ);
             FileChannel wamrgChannel = FileChannel.open(wamrgRoute, StandardOpenOption.READ)) {

            MappedByteBuffer slusBuffer = slusChannel.map(FileChannel.MapMode.READ_ONLY, 0, slusChannel.size());
            slusBuffer.order(ByteOrder.LITTLE_ENDIAN);

            MappedByteBuffer wamrgBuffer = wamrgChannel.map(FileChannel.MapMode.READ_ONLY, 0, wamrgChannel.size());
            wamrgBuffer.order(ByteOrder.LITTLE_ENDIAN);

            CardTextData cardNameData = CardBitCodec.unpackName(slusBuffer, id);
            CardTextData cardDescriptionData = CardBitCodec.unpackDescription(slusBuffer, id);
            CardMainStatsData cardMainStatsData = CardBitCodec.unpackMainStats(slusBuffer, id);
            CardSecondaryStatsData cardSecondaryStatsData = CardBitCodec.unpackSecondaryStats(slusBuffer, id);

            byte[] bigCardArt = CardBitCodec.unpackBigCardArt(wamrgBuffer, id);
            byte[] smallCardArt = CardBitCodec.unpackSmallCardArt(wamrgBuffer, id);
            CardPasswordCostData cardPasswordCostData = CardBitCodec.unpackPasswordAndStarchipCost(wamrgBuffer, id);

            return BinaryCardMapper.toDomain(
                    id,
                    cardMainStatsData,
                    cardSecondaryStatsData,
                    cardNameData,
                    cardDescriptionData,
                    cardPasswordCostData,
                    bigCardArt,
                    smallCardArt
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<String> findAll() {
        Path slus014Route = Paths.get("src/main/resources/static/yfm-files/SLUS_014.11");
        Path wamrgRoute = Paths.get("src/main/resources/static/yfm-files/WA_MRG.MRG");

        try (FileChannel slusChannel = FileChannel.open(slus014Route, StandardOpenOption.READ);
             FileChannel wamrgChannel = FileChannel.open(wamrgRoute, StandardOpenOption.READ)) {

            MappedByteBuffer slusBuffer = slusChannel.map(FileChannel.MapMode.READ_ONLY, 0, slusChannel.size());
            slusBuffer.order(ByteOrder.LITTLE_ENDIAN);

            MappedByteBuffer wamrgBuffer = wamrgChannel.map(FileChannel.MapMode.READ_ONLY, 0, wamrgChannel.size());
            wamrgBuffer.order(ByteOrder.LITTLE_ENDIAN);

            List<String> cardNames = new ArrayList<>();

            for (int i = 1; i <= 722; i++) {
                CardTextData cardNameData = CardBitCodec.unpackName(slusBuffer, i);
                cardNames.add(cardNameData.text());
            }

            return cardNames;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
