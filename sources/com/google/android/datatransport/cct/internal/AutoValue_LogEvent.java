package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_LogEvent extends LogEvent {
    private final Integer eventCode;
    private final long eventTimeMs;
    private final long eventUptimeMs;
    private final NetworkConnectionInfo networkConnectionInfo;
    private final byte[] sourceExtension;
    private final String sourceExtensionJsonProto3;
    private final long timezoneOffsetSeconds;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_LogEvent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends LogEvent.Builder {
        private Integer eventCode;
        private Long eventTimeMs;
        private Long eventUptimeMs;
        private NetworkConnectionInfo networkConnectionInfo;
        private byte[] sourceExtension;
        private String sourceExtensionJsonProto3;
        private Long timezoneOffsetSeconds;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent build() {
            String r1 = "";
            if (this.eventTimeMs != null) goto L6;
            r1 = " eventTimeMs";
        L6:
            if (this.eventUptimeMs != null) goto L9;
            r1 = r1 + " eventUptimeMs";
        L9:
            if (this.timezoneOffsetSeconds != null) goto L12;
            r1 = r1 + " timezoneOffsetSeconds";
        L12:
            if (r1.isEmpty() == false) goto L16;
            return new AutoValue_LogEvent(this.eventTimeMs.longValue(), this.eventCode, this.eventUptimeMs.longValue(), this.sourceExtension, this.sourceExtensionJsonProto3, this.timezoneOffsetSeconds.longValue(), this.networkConnectionInfo, null);
        L16:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder setEventCode(@Nullable Integer r1) {
            this.eventCode = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder setEventTimeMs(long r1) {
            this.eventTimeMs = Long.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder setEventUptimeMs(long r1) {
            this.eventUptimeMs = Long.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder setNetworkConnectionInfo(@Nullable NetworkConnectionInfo r1) {
            this.networkConnectionInfo = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        LogEvent.Builder setSourceExtension(@Nullable byte[] r1) {
            this.sourceExtension = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        LogEvent.Builder setSourceExtensionJsonProto3(@Nullable String r1) {
            this.sourceExtensionJsonProto3 = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogEvent.Builder
        public LogEvent.Builder setTimezoneOffsetSeconds(long r1) {
            this.timezoneOffsetSeconds = Long.valueOf(r1);
            return this;
        }
    }

    private AutoValue_LogEvent(long r1, @Nullable Integer r3, long r4, @Nullable byte[] r6, @Nullable String r7, long r8, @Nullable NetworkConnectionInfo r10) {
        this.eventTimeMs = r1;
        this.eventCode = r3;
        this.eventUptimeMs = r4;
        this.sourceExtension = r6;
        this.sourceExtensionJsonProto3 = r7;
        this.timezoneOffsetSeconds = r8;
        this.networkConnectionInfo = r10;
    }

    /* synthetic */ AutoValue_LogEvent(long r1, Integer r3, long r4, byte[] r6, String r7, long r8, NetworkConnectionInfo r10, AnonymousClass1 r11) {
        this(r1, r3, r4, r6, r7, r8, r10);
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof LogEvent) == false) goto L42;
        LogEvent r9 = (LogEvent) r8;
        if (this.eventTimeMs != r9.getEventTimeMs()) goto L40;
        Integer r1 = this.eventCode;
        if (r1 != null) goto L15;
        if (r9.getEventCode() != null) goto L40;
    L17:
        if (this.eventUptimeMs != r9.getEventUptimeMs()) goto L40;
        byte[] r2 = this.sourceExtension;
        if ((r9 instanceof AutoValue_LogEvent) == false) goto L21;
        byte[] r3 = ((AutoValue_LogEvent) r9).sourceExtension;
    L23:
        if (Arrays.equals(r2, r3) == false) goto L40;
        String r4 = this.sourceExtensionJsonProto3;
        if (r4 != null) goto L30;
        if (r9.getSourceExtensionJsonProto3() != null) goto L40;
    L32:
        if (this.timezoneOffsetSeconds != r9.getTimezoneOffsetSeconds()) goto L40;
        NetworkConnectionInfo r5 = this.networkConnectionInfo;
        NetworkConnectionInfo r10 = r9.getNetworkConnectionInfo();
        if (r5 != null) goto L38;
        if (r10 != null) goto L40;
        return true;
    L38:
        if (r5.equals(r10) == false) goto L40;
        return true;
    L30:
        if (r4.equals(r9.getSourceExtensionJsonProto3()) == false) goto L40;
    L21:
        r3 = r9.getSourceExtension();
        goto L23
    L15:
        if (r1.equals(r9.getEventCode()) == true) goto L17;
    L40:
        return false;
    L42:
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public Integer getEventCode() {
        return this.eventCode;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long getEventTimeMs() {
        return this.eventTimeMs;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long getEventUptimeMs() {
        return this.eventUptimeMs;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public NetworkConnectionInfo getNetworkConnectionInfo() {
        return this.networkConnectionInfo;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public byte[] getSourceExtension() {
        return this.sourceExtension;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    @Nullable
    public String getSourceExtensionJsonProto3() {
        return this.sourceExtensionJsonProto3;
    }

    @Override // com.google.android.datatransport.cct.internal.LogEvent
    public long getTimezoneOffsetSeconds() {
        return this.timezoneOffsetSeconds;
    }

    public int hashCode() {
        long r0 = this.eventTimeMs;
        int r1 = (((int) (r0 ^ (r0 >>> 32))) ^ 1000003) * 1000003;
        Integer r3 = this.eventCode;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        long r6 = this.eventUptimeMs;
        int r2 = (((((r1 ^ r5) * 1000003) ^ ((int) (r6 ^ (r6 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.sourceExtension)) * 1000003;
        String r7 = this.sourceExtensionJsonProto3;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        long r9 = this.timezoneOffsetSeconds;
        int r10 = (((r2 ^ r8) * 1000003) ^ ((int) ((r9 >>> 32) ^ r9))) * 1000003;
        NetworkConnectionInfo r11 = this.networkConnectionInfo;
        if (r11 == null) goto L15;
        r4 = r11.hashCode();
    L15:
        return r10 ^ r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.eventTimeMs + ", eventCode=" + this.eventCode + ", eventUptimeMs=" + this.eventUptimeMs + ", sourceExtension=" + Arrays.toString(this.sourceExtension) + ", sourceExtensionJsonProto3=" + this.sourceExtensionJsonProto3 + ", timezoneOffsetSeconds=" + this.timezoneOffsetSeconds + ", networkConnectionInfo=" + this.networkConnectionInfo + "}";
    }
}
