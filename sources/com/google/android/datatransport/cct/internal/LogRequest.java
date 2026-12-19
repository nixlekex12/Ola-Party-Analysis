package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class LogRequest {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract LogRequest build();

        @NonNull
        public abstract Builder setClientInfo(@Nullable ClientInfo r1);

        @NonNull
        public abstract Builder setLogEvents(@Nullable List<LogEvent> r1);

        @NonNull
        abstract Builder setLogSource(@Nullable Integer r1);

        @NonNull
        abstract Builder setLogSourceName(@Nullable String r1);

        @NonNull
        public abstract Builder setQosTier(@Nullable QosTier r1);

        @NonNull
        public abstract Builder setRequestTimeMs(long r1);

        @NonNull
        public abstract Builder setRequestUptimeMs(long r1);

        @NonNull
        public Builder setSource(int r1) {
            return setLogSource(Integer.valueOf(r1));
        }

        @NonNull
        public Builder setSource(@NonNull String r1) {
            return setLogSourceName(r1);
        }
    }

    public LogRequest() {
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_LogRequest.Builder();
    }

    @Nullable
    public abstract ClientInfo getClientInfo();

    @Nullable
    @Encodable.Field(name = "logEvent")
    public abstract List<LogEvent> getLogEvents();

    @Nullable
    public abstract Integer getLogSource();

    @Nullable
    public abstract String getLogSourceName();

    @Nullable
    public abstract QosTier getQosTier();

    public abstract long getRequestTimeMs();

    public abstract long getRequestUptimeMs();
}
