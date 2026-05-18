package asia.rgp.myfish.domain.model;

import java.util.UUID;

public record UserWallet(
    UUID userId,
    long gold,
    long gem,
    long heart,
    long pearl
) {}
