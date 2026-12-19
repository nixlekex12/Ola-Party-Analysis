package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.auto.value.AutoValue;
import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
abstract class EventStoreConfig {
    static final EventStoreConfig DEFAULT = null;

    @AutoValue.Builder
    static abstract class Builder {
        Builder() {
        }

        abstract EventStoreConfig build();

        abstract Builder setCriticalSectionEnterTimeoutMs(int r1);

        abstract Builder setEventCleanUpAge(long r1);

        abstract Builder setLoadBatchSize(int r1);

        abstract Builder setMaxBlobByteSizePerRow(int r1);

        abstract Builder setMaxStorageSizeInBytes(long r1);
    }

    static {
        DEFAULT = builder().setMaxStorageSizeInBytes(10485760).setLoadBatchSize(CrashConfig.DEFAULT_MAX_NO_OF_LINES).setCriticalSectionEnterTimeoutMs(HwBuildEx.VersionCodes.CUR_DEVELOPMENT).setEventCleanUpAge(604800000).setMaxBlobByteSizePerRow(81920).build();
    }

    EventStoreConfig() {
    }

    static Builder builder() {
        return new AutoValue_EventStoreConfig.Builder();
    }

    abstract int getCriticalSectionEnterTimeoutMs();

    abstract long getEventCleanUpAge();

    abstract int getLoadBatchSize();

    abstract int getMaxBlobByteSizePerRow();

    abstract long getMaxStorageSizeInBytes();

    Builder toBuilder() {
        return builder().setMaxStorageSizeInBytes(getMaxStorageSizeInBytes()).setLoadBatchSize(getLoadBatchSize()).setCriticalSectionEnterTimeoutMs(getCriticalSectionEnterTimeoutMs()).setEventCleanUpAge(getEventCleanUpAge()).setMaxBlobByteSizePerRow(getMaxBlobByteSizePerRow());
    }
}
