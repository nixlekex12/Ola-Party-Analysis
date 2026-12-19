package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_EventStoreConfig extends EventStoreConfig {
    private final int criticalSectionEnterTimeoutMs;
    private final long eventCleanUpAge;
    private final int loadBatchSize;
    private final int maxBlobByteSizePerRow;
    private final long maxStorageSizeInBytes;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.persistence.AutoValue_EventStoreConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends EventStoreConfig.Builder {
        private Integer criticalSectionEnterTimeoutMs;
        private Long eventCleanUpAge;
        private Integer loadBatchSize;
        private Integer maxBlobByteSizePerRow;
        private Long maxStorageSizeInBytes;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig build() {
            String r1 = "";
            if (this.maxStorageSizeInBytes != null) goto L6;
            r1 = " maxStorageSizeInBytes";
        L6:
            if (this.loadBatchSize != null) goto L9;
            r1 = r1 + " loadBatchSize";
        L9:
            if (this.criticalSectionEnterTimeoutMs != null) goto L12;
            r1 = r1 + " criticalSectionEnterTimeoutMs";
        L12:
            if (this.eventCleanUpAge != null) goto L15;
            r1 = r1 + " eventCleanUpAge";
        L15:
            if (this.maxBlobByteSizePerRow != null) goto L18;
            r1 = r1 + " maxBlobByteSizePerRow";
        L18:
            if (r1.isEmpty() == false) goto L22;
            return new AutoValue_EventStoreConfig(this.maxStorageSizeInBytes.longValue(), this.loadBatchSize.intValue(), this.criticalSectionEnterTimeoutMs.intValue(), this.eventCleanUpAge.longValue(), this.maxBlobByteSizePerRow.intValue(), null);
        L22:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder setCriticalSectionEnterTimeoutMs(int r1) {
            this.criticalSectionEnterTimeoutMs = Integer.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder setEventCleanUpAge(long r1) {
            this.eventCleanUpAge = Long.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder setLoadBatchSize(int r1) {
            this.loadBatchSize = Integer.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder setMaxBlobByteSizePerRow(int r1) {
            this.maxBlobByteSizePerRow = Integer.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder setMaxStorageSizeInBytes(long r1) {
            this.maxStorageSizeInBytes = Long.valueOf(r1);
            return this;
        }
    }

    private AutoValue_EventStoreConfig(long r1, int r3, int r4, long r5, int r7) {
        this.maxStorageSizeInBytes = r1;
        this.loadBatchSize = r3;
        this.criticalSectionEnterTimeoutMs = r4;
        this.eventCleanUpAge = r5;
        this.maxBlobByteSizePerRow = r7;
    }

    /* synthetic */ AutoValue_EventStoreConfig(long r1, int r3, int r4, long r5, int r7, AnonymousClass1 r8) {
        this(r1, r3, r4, r5, r7);
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof EventStoreConfig) == false) goto L20;
        EventStoreConfig r9 = (EventStoreConfig) r8;
        if (this.maxStorageSizeInBytes == r9.getMaxStorageSizeInBytes()) goto L10;
    L18:
        return false;
    L10:
        if (this.loadBatchSize != r9.getLoadBatchSize()) goto L18;
        if (this.criticalSectionEnterTimeoutMs != r9.getCriticalSectionEnterTimeoutMs()) goto L18;
        if (this.eventCleanUpAge != r9.getEventCleanUpAge()) goto L18;
        if (this.maxBlobByteSizePerRow != r9.getMaxBlobByteSizePerRow()) goto L18;
        return true;
    L20:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int getCriticalSectionEnterTimeoutMs() {
        return this.criticalSectionEnterTimeoutMs;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    long getEventCleanUpAge() {
        return this.eventCleanUpAge;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int getLoadBatchSize() {
        return this.loadBatchSize;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int getMaxBlobByteSizePerRow() {
        return this.maxBlobByteSizePerRow;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    long getMaxStorageSizeInBytes() {
        return this.maxStorageSizeInBytes;
    }

    public int hashCode() {
        long r0 = this.maxStorageSizeInBytes;
        int r1 = (((((((int) (r0 ^ (r0 >>> 32))) ^ 1000003) * 1000003) ^ this.loadBatchSize) * 1000003) ^ this.criticalSectionEnterTimeoutMs) * 1000003;
        long r3 = this.eventCleanUpAge;
        int r2 = this.maxBlobByteSizePerRow;
        return r2 ^ ((r1 ^ ((int) ((r3 >>> 32) ^ r3))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.maxStorageSizeInBytes + ", loadBatchSize=" + this.loadBatchSize + ", criticalSectionEnterTimeoutMs=" + this.criticalSectionEnterTimeoutMs + ", eventCleanUpAge=" + this.eventCleanUpAge + ", maxBlobByteSizePerRow=" + this.maxBlobByteSizePerRow + "}";
    }
}
