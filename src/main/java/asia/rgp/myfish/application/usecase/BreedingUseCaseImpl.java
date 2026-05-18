package asia.rgp.myfish.application.usecase;

import asia.rgp.myfish.application.port.in.BreedingUseCase;
import asia.rgp.myfish.domain.model.FishDNA;
import asia.rgp.myfish.domain.model.FishEntity;
import java.util.UUID;
import org.springframework.stereotype.Service;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class BreedingUseCaseImpl implements BreedingUseCase {

    private static final Pattern PART_TIER_PATTERN = Pattern.compile("(.*)_T(\\d+)");

    @Override
    public FishEntity breedFish(FishEntity dad, FishEntity mom, int aquaLevel, double itemBuff) {
        double baseMutationRate = calculateMutationRate(dad.currentLevel(), mom.currentLevel(), aquaLevel) + itemBuff;
        
        String head = roll5050() ? dad.dna().head() : mom.dna().head();
        String body = roll5050() ? dad.dna().body() : mom.dna().body();
        String tail = roll5050() ? dad.dna().tail() : mom.dna().tail();
        String color = blendColors(dad.dna().color(), mom.dna().color());

        if (ThreadLocalRandom.current().nextDouble() < baseMutationRate) head = upgradePartTier(head);
        if (ThreadLocalRandom.current().nextDouble() < baseMutationRate) body = upgradePartTier(body);
        if (ThreadLocalRandom.current().nextDouble() < baseMutationRate) tail = upgradePartTier(tail);

        double heroPotential = (dad.dna().heroGenePotential() + mom.dna().heroGenePotential()) / 2.0;
        
        FishDNA childDNA = new FishDNA(head, body, tail, color, heroPotential);
        int childTier = calculateFinalTier(childDNA);

        if (rollHeroJackpot(childTier, baseMutationRate, heroPotential)) {
            return generateHeroFish(childDNA, dad.userId());
        }

        return createStandardFish(childDNA, childTier, dad.userId());
    }

    private double calculateMutationRate(int dadLevel, int momLevel, int aquaLevel) {
        return 0.05 + (dadLevel + momLevel) * 0.001 + (aquaLevel * 0.002);
    }

    private boolean roll5050() {
        return ThreadLocalRandom.current().nextBoolean();
    }

    private String upgradePartTier(String part) {
        if (part == null) return null;
        Matcher matcher = PART_TIER_PATTERN.matcher(part);
        if (matcher.matches()) {
            String prefix = matcher.group(1);
            int tier = Integer.parseInt(matcher.group(2));
            if (tier < 5) { // Assuming 5 is max normal tier, 6 is hero
                return prefix + "_T" + (tier + 1);
            }
        }
        return part;
    }

    private String blendColors(String color1, String color2) {
        // Dummy logic for now
        return roll5050() ? color1 : color2;
    }

    private int calculateFinalTier(FishDNA dna) {
        int headTier = extractTier(dna.head());
        int bodyTier = extractTier(dna.body());
        int tailTier = extractTier(dna.tail());
        return Math.min(5, Math.max(1, (headTier + bodyTier + tailTier) / 3));
    }
    
    private int extractTier(String part) {
        if (part == null) return 1;
        Matcher matcher = PART_TIER_PATTERN.matcher(part);
        if (matcher.matches()) {
            return Integer.parseInt(matcher.group(2));
        }
        return 1;
    }

    private boolean rollHeroJackpot(int baseTier, double mutationRate, double heroPotential) {
        if (baseTier < 4) return false;
        double chance = 0.01 + mutationRate * 0.1 + heroPotential;
        return ThreadLocalRandom.current().nextDouble() < chance;
    }

    private FishEntity generateHeroFish(FishDNA baseDna, UUID userId) {
        FishDNA heroDna = new FishDNA(
            baseDna.head().replaceFirst("_T\\d+", "_T6"),
            baseDna.body().replaceFirst("_T\\d+", "_T6"),
            baseDna.tail().replaceFirst("_T\\d+", "_T6"),
            baseDna.color(),
            0.0
        );
        return FishEntity.builder()
            .id(UUID.randomUUID())
            .userId(userId)
            .tier(6)
            .dna(heroDna)
            .build();
    }

    private FishEntity createStandardFish(FishDNA dna, int tier, UUID userId) {
        return FishEntity.builder()
            .id(UUID.randomUUID())
            .userId(userId)
            .tier(tier)
            .dna(dna)
            .build();
    }
}
