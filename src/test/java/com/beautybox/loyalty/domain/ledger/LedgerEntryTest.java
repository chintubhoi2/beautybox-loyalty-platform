package com.beautybox.loyalty.domain.ledger;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LedgerEntryTest {

    @Test
    void shouldReturnPositivePointsForCredit() {
        LedgerEntry entry = createEntry(PointDirection.CREDIT, 500);

        assertThat(entry.signedPoints()).isEqualTo(500);
    }

    @Test
    void shouldReturnNegativePointsForDebit() {
        LedgerEntry entry = createEntry(PointDirection.DEBIT, 300);

        assertThat(entry.signedPoints()).isEqualTo(-300);
    }

    @Test
    void shouldRejectZeroPoints() {
        assertThatThrownBy(() -> createEntry(PointDirection.CREDIT, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("points must be greater than zero");
    }

    private LedgerEntry createEntry(PointDirection direction, long points) {
        return new LedgerEntry(
                UUID.randomUUID(),
                UUID.randomUUID(),
                LedgerEntryType.PURCHASE_EARNED,
                direction,
                points,
                "order-10001",
                Instant.parse("2026-08-23T00:00:00Z")
        );
    }
}