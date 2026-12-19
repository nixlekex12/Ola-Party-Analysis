package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class LogEvent {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract LogEvent build();

        @NonNull
        public abstract Builder setEventCode(@Nullable Integer r1);

        @NonNull
        public abstract Builder setEventTimeMs(long r1);

        @NonNull
        public abstract Builder setEventUptimeMs(long r1);

        @NonNull
        public abstract Builder setNetworkConnectionInfo(@Nullable NetworkConnectionInfo r1);

        @NonNull
        abstract Builder setSourceExtension(@Nullable byte[] r1);

        @NonNull
        abstract Builder setSourceExtensionJsonProto3(@Nullable String r1);

        @NonNull
        public abstract Builder setTimezoneOffsetSeconds(long r1);
    }

    public LogEvent() {
    }

    private static Builder builder() {
        return new AutoValue_LogEvent.Builder();
    }

    @NonNull
    public static Builder jsonBuilder(@NonNull String r1) {
        return builder().setSourceExtensionJsonProto3(r1);
    }

    @NonNull
    public static Builder protoBuilder(@NonNull byte[] r1) {
        return builder().setSourceExtension(r1);
    }

    @Nullable
    public abstract Integer getEventCode();

    public abstract long getEventTimeMs();

    public abstract long getEventUptimeMs();

    @Nullable
    public abstract NetworkConnectionInfo getNetworkConnectionInfo();

    @Nullable
    public abstract byte[] getSourceExtension();

    @Nullable
    public abstract String getSourceExtensionJsonProto3();

    public abstract long getTimezoneOffsetSeconds();
}
