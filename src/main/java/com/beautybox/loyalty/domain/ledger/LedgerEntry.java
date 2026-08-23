package com.beautybox.loyalty.domain.ledger;


import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record LedgerEntry(
        UUID id,
        UUID loyaltyAccountId,
        LedgerEntryType type,
        PointDirection direction,
        long points,
        String referenceId,
        Instant occurredAt
) {

    public LedgerEntry {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(loyaltyAccountId, "loyaltyAccountId must not be null");
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(direction, "direction must not be null");
        Objects.requireNonNull(occurredAt, "occurredAt must not be null");

        if (points <= 0) {
            throw new IllegalArgumentException("points must be greater than zero");
        }

        if (referenceId == null || referenceId.isBlank()) {
            throw new IllegalArgumentException("referenceId must not be blank");
        }
    }

    public long signedPoints() {
        return direction.apply(points);
    }
}
