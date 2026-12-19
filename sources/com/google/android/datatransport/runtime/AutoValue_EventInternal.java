package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_EventInternal extends EventInternal {
    private final Map<String, String> autoMetadata;
    private final Integer code;
    private final EncodedPayload encodedPayload;
    private final long eventMillis;
    private final String transportName;
    private final long uptimeMillis;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.AutoValue_EventInternal$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends EventInternal.Builder {
        private Map<String, String> autoMetadata;
        private Integer code;
        private EncodedPayload encodedPayload;
        private Long eventMillis;
        private String transportName;
        private Long uptimeMillis;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal build() {
            String r1 = "";
            if (this.transportName != null) goto L6;
            r1 = " transportName";
        L6:
            if (this.encodedPayload != null) goto L9;
            r1 = r1 + " encodedPayload";
        L9:
            if (this.eventMillis != null) goto L12;
            r1 = r1 + " eventMillis";
        L12:
            if (this.uptimeMillis != null) goto L15;
            r1 = r1 + " uptimeMillis";
        L15:
            if (this.autoMetadata != null) goto L18;
            r1 = r1 + " autoMetadata";
        L18:
            if (r1.isEmpty() == false) goto L22;
            return new AutoValue_EventInternal(this.transportName, this.code, this.encodedPayload, this.eventMillis.longValue(), this.uptimeMillis.longValue(), this.autoMetadata, null);
        L22:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        protected Map<String, String> getAutoMetadata() {
            Map<String, String> r0 = this.autoMetadata;
            if (r0 == null) goto L6;
            return r0;
        L6:
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        protected EventInternal.Builder setAutoMetadata(Map<String, String> r2) {
            if (r2 == null) goto L6;
            this.autoMetadata = r2;
            return this;
        L6:
            throw new NullPointerException("Null autoMetadata");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder setCode(Integer r1) {
            this.code = r1;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder setEncodedPayload(EncodedPayload r2) {
            if (r2 == null) goto L6;
            this.encodedPayload = r2;
            return this;
        L6:
            throw new NullPointerException("Null encodedPayload");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder setEventMillis(long r1) {
            this.eventMillis = Long.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder setTransportName(String r2) {
            if (r2 == null) goto L6;
            this.transportName = r2;
            return this;
        L6:
            throw new NullPointerException("Null transportName");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.Builder
        public EventInternal.Builder setUptimeMillis(long r1) {
            this.uptimeMillis = Long.valueOf(r1);
            return this;
        }
    }

    private AutoValue_EventInternal(String r1, @Nullable Integer r2, EncodedPayload r3, long r4, long r6, Map<String, String> r8) {
        this.transportName = r1;
        this.code = r2;
        this.encodedPayload = r3;
        this.eventMillis = r4;
        this.uptimeMillis = r6;
        this.autoMetadata = r8;
    }

    /* synthetic */ AutoValue_EventInternal(String r1, Integer r2, EncodedPayload r3, long r4, long r6, Map r8, AnonymousClass1 r9) {
        this(r1, r2, r3, r4, r6, r8);
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof EventInternal) == false) goto L27;
        EventInternal r9 = (EventInternal) r8;
        if (this.transportName.equals(r9.getTransportName()) == false) goto L25;
        Integer r1 = this.code;
        if (r1 != null) goto L15;
        if (r9.getCode() != null) goto L25;
    L17:
        if (this.encodedPayload.equals(r9.getEncodedPayload()) == false) goto L25;
        if (this.eventMillis != r9.getEventMillis()) goto L25;
        if (this.uptimeMillis != r9.getUptimeMillis()) goto L25;
        if (this.autoMetadata.equals(r9.getAutoMetadata()) == false) goto L25;
        return true;
    L15:
        if (r1.equals(r9.getCode()) == true) goto L17;
    L25:
        return false;
    L27:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    protected Map<String, String> getAutoMetadata() {
        return this.autoMetadata;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    @Nullable
    public Integer getCode() {
        return this.code;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public EncodedPayload getEncodedPayload() {
        return this.encodedPayload;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public long getEventMillis() {
        return this.eventMillis;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public String getTransportName() {
        return this.transportName;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public long getUptimeMillis() {
        return this.uptimeMillis;
    }

    public int hashCode() {
        int r0 = (this.transportName.hashCode() ^ 1000003) * 1000003;
        Integer r2 = this.code;
        if (r2 != null) goto L5;
        int r3 = 0;
    L6:
        int r1 = (((r0 ^ r3) * 1000003) ^ this.encodedPayload.hashCode()) * 1000003;
        long r4 = this.eventMillis;
        int r5 = (r1 ^ ((int) (r4 ^ (r4 >>> 32)))) * 1000003;
        long r6 = this.uptimeMillis;
        return ((r5 ^ ((int) (r6 ^ (r6 >>> 32)))) * 1000003) ^ this.autoMetadata.hashCode();
    L5:
        r3 = r2.hashCode();
        goto L6
    }

    public String toString() {
        return "EventInternal{transportName=" + this.transportName + ", code=" + this.code + ", encodedPayload=" + this.encodedPayload + ", eventMillis=" + this.eventMillis + ", uptimeMillis=" + this.uptimeMillis + ", autoMetadata=" + this.autoMetadata + "}";
    }
}
