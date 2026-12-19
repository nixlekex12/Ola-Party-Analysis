package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_LogRequest extends LogRequest {
    private final ClientInfo clientInfo;
    private final List<LogEvent> logEvents;
    private final Integer logSource;
    private final String logSourceName;
    private final QosTier qosTier;
    private final long requestTimeMs;
    private final long requestUptimeMs;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_LogRequest$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends LogRequest.Builder {
        private ClientInfo clientInfo;
        private List<LogEvent> logEvents;
        private Integer logSource;
        private String logSourceName;
        private QosTier qosTier;
        private Long requestTimeMs;
        private Long requestUptimeMs;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest build() {
            String r1 = "";
            if (this.requestTimeMs != null) goto L6;
            r1 = " requestTimeMs";
        L6:
            if (this.requestUptimeMs != null) goto L9;
            r1 = r1 + " requestUptimeMs";
        L9:
            if (r1.isEmpty() == false) goto L13;
            return new AutoValue_LogRequest(this.requestTimeMs.longValue(), this.requestUptimeMs.longValue(), this.clientInfo, this.logSource, this.logSourceName, this.logEvents, this.qosTier, null);
        L13:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder setClientInfo(@Nullable ClientInfo r1) {
            this.clientInfo = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder setLogEvents(@Nullable List<LogEvent> r1) {
            this.logEvents = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        LogRequest.Builder setLogSource(@Nullable Integer r1) {
            this.logSource = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        LogRequest.Builder setLogSourceName(@Nullable String r1) {
            this.logSourceName = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder setQosTier(@Nullable QosTier r1) {
            this.qosTier = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder setRequestTimeMs(long r1) {
            this.requestTimeMs = Long.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.LogRequest.Builder
        public LogRequest.Builder setRequestUptimeMs(long r1) {
            this.requestUptimeMs = Long.valueOf(r1);
            return this;
        }
    }

    private AutoValue_LogRequest(long r1, long r3, @Nullable ClientInfo r5, @Nullable Integer r6, @Nullable String r7, @Nullable List<LogEvent> r8, @Nullable QosTier r9) {
        this.requestTimeMs = r1;
        this.requestUptimeMs = r3;
        this.clientInfo = r5;
        this.logSource = r6;
        this.logSourceName = r7;
        this.logEvents = r8;
        this.qosTier = r9;
    }

    /* synthetic */ AutoValue_LogRequest(long r1, long r3, ClientInfo r5, Integer r6, String r7, List r8, QosTier r9, AnonymousClass1 r10) {
        this(r1, r3, r5, r6, r7, r8, r9);
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof LogRequest) == false) goto L48;
        LogRequest r9 = (LogRequest) r8;
        if (this.requestTimeMs == r9.getRequestTimeMs()) goto L10;
    L46:
        return false;
    L10:
        if (this.requestUptimeMs != r9.getRequestUptimeMs()) goto L46;
        ClientInfo r1 = this.clientInfo;
        if (r1 != null) goto L17;
        if (r9.getClientInfo() != null) goto L46;
    L18:
        Integer r2 = this.logSource;
        if (r2 != null) goto L24;
        if (r9.getLogSource() != null) goto L46;
    L25:
        String r3 = this.logSourceName;
        if (r3 != null) goto L31;
        if (r9.getLogSourceName() != null) goto L46;
    L32:
        List<LogEvent> r4 = this.logEvents;
        if (r4 != null) goto L38;
        if (r9.getLogEvents() != null) goto L46;
    L39:
        QosTier r5 = this.qosTier;
        QosTier r10 = r9.getQosTier();
        if (r5 != null) goto L44;
        if (r10 != null) goto L46;
        return true;
    L44:
        if (r5.equals(r10) == false) goto L46;
        return true;
    L38:
        if (r4.equals(r9.getLogEvents()) == false) goto L46;
    L31:
        if (r3.equals(r9.getLogSourceName()) == false) goto L46;
    L24:
        if (r2.equals(r9.getLogSource()) == false) goto L46;
    L17:
        if (r1.equals(r9.getClientInfo()) == false) goto L46;
    L48:
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    public ClientInfo getClientInfo() {
        return this.clientInfo;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    @Encodable.Field(name = "logEvent")
    public List<LogEvent> getLogEvents() {
        return this.logEvents;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    public Integer getLogSource() {
        return this.logSource;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    public String getLogSourceName() {
        return this.logSourceName;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    @Nullable
    public QosTier getQosTier() {
        return this.qosTier;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public long getRequestTimeMs() {
        return this.requestTimeMs;
    }

    @Override // com.google.android.datatransport.cct.internal.LogRequest
    public long getRequestUptimeMs() {
        return this.requestUptimeMs;
    }

    public int hashCode() {
        long r0 = this.requestTimeMs;
        int r1 = (((int) (r0 ^ (r0 >>> 32))) ^ 1000003) * 1000003;
        long r3 = this.requestUptimeMs;
        int r2 = (r1 ^ ((int) ((r3 >>> 32) ^ r3))) * 1000003;
        ClientInfo r4 = this.clientInfo;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r2 ^ r6) * 1000003;
        Integer r8 = this.logSource;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 ^ r9) * 1000003;
        String r11 = this.logSourceName;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 ^ r12) * 1000003;
        List<LogEvent> r14 = this.logEvents;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 ^ r15) * 1000003;
        QosTier r17 = this.qosTier;
        if (r17 == null) goto L23;
        r5 = r17.hashCode();
    L23:
        return r16 ^ r5;
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.requestTimeMs + ", requestUptimeMs=" + this.requestUptimeMs + ", clientInfo=" + this.clientInfo + ", logSource=" + this.logSource + ", logSourceName=" + this.logSourceName + ", logEvents=" + this.logEvents + ", qosTier=" + this.qosTier + "}";
    }
}
