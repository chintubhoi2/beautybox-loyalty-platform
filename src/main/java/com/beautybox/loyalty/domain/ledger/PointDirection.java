package com.beautybox.loyalty.domain.ledger;

public enum PointDirection {
    CREDIT {
        @Override
        public long apply(long points) {
            return points;
        }
    },

    DEBIT {
        @Override
        public long apply(long points) {
            return -points;
        }
    };

    public abstract long apply(long points);
}
