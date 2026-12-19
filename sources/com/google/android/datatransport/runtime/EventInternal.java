package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class EventInternal {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public final Builder addMetadata(String r2, int r3) {
            getAutoMetadata().put(r2, String.valueOf(r3));
            return this;
        }

        public final Builder addMetadata(String r2, long r3) {
            getAutoMetadata().put(r2, String.valueOf(r3));
            return this;
        }

        public final Builder addMetadata(String r2, String r3) {
            getAutoMetadata().put(r2, r3);
            return this;
        }

        public abstract EventInternal build();

        protected abstract Map<String, String> getAutoMetadata();

        protected abstract Builder setAutoMetadata(Map<String, String> r1);

        public abstract Builder setCode(Integer r1);

        public abstract Builder setEncodedPayload(EncodedPayload r1);

        public abstract Builder setEventMillis(long r1);

        public abstract Builder setTransportName(String r1);

        public abstract Builder setUptimeMillis(long r1);
    }

    public EventInternal() {
    }

    public static Builder builder() {
        return new AutoValue_EventInternal.Builder().setAutoMetadata(new HashMap());
    }

    public final String get(String r2) {
        String r3 = getAutoMetadata().get(r2);
        if (r3 != null) goto L6;
        return "";
    L6:
        return r3;
    }

    protected abstract Map<String, String> getAutoMetadata();

    @Nullable
    public abstract Integer getCode();

    public abstract EncodedPayload getEncodedPayload();

    public abstract long getEventMillis();

    public final int getInteger(String r2) {
        String r3 = getAutoMetadata().get(r2);
        if (r3 != null) goto L6;
        return 0;
    L6:
        return Integer.valueOf(r3).intValue();
    }

    public final long getLong(String r3) {
        String r4 = getAutoMetadata().get(r3);
        if (r4 != null) goto L6;
        return 0;
    L6:
        return Long.valueOf(r4).longValue();
    }

    public final Map<String, String> getMetadata() {
        return Collections.unmodifiableMap(getAutoMetadata());
    }

    public final String getOrDefault(String r2, String r3) {
        String r4 = getAutoMetadata().get(r2);
        if (r4 != null) goto L6;
        return r3;
    L6:
        return r4;
    }

    @Deprecated
    public byte[] getPayload() {
        return getEncodedPayload().getBytes();
    }

    public abstract String getTransportName();

    public abstract long getUptimeMillis();

    public Builder toBuilder() {
        return new AutoValue_EventInternal.Builder().setTransportName(getTransportName()).setCode(getCode()).setEncodedPayload(getEncodedPayload()).setEventMillis(getEventMillis()).setUptimeMillis(getUptimeMillis()).setAutoMetadata(new HashMap(getAutoMetadata()));
    }
}
