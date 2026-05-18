package asia.rgp.myfish.domain.model;

import java.util.UUID;

public record UserAquarium(
    UUID userId, 
    int level, 
    int cleanliness, 
    int decoScore
) {}
