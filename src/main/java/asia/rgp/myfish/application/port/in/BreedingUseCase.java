package asia.rgp.myfish.application.port.in;

import asia.rgp.myfish.domain.model.FishEntity;

public interface BreedingUseCase {
    FishEntity breedFish(FishEntity dad, FishEntity mom, int aquaLevel, double itemBuff);
}
