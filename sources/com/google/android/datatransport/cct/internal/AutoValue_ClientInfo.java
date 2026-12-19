package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_ClientInfo extends ClientInfo {
    private final AndroidClientInfo androidClientInfo;
    private final ClientInfo.ClientType clientType;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_ClientInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends ClientInfo.Builder {
        private AndroidClientInfo androidClientInfo;
        private ClientInfo.ClientType clientType;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        public ClientInfo build() {
            return new AutoValue_ClientInfo(this.clientType, this.androidClientInfo, null);
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        public ClientInfo.Builder setAndroidClientInfo(@Nullable AndroidClientInfo r1) {
            this.androidClientInfo = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        public ClientInfo.Builder setClientType(@Nullable ClientInfo.ClientType r1) {
            this.clientType = r1;
            return this;
        }
    }

    private AutoValue_ClientInfo(@Nullable ClientInfo.ClientType r1, @Nullable AndroidClientInfo r2) {
        this.clientType = r1;
        this.androidClientInfo = r2;
    }

    /* synthetic */ AutoValue_ClientInfo(ClientInfo.ClientType r1, AndroidClientInfo r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClientInfo) == false) goto L23;
        ClientInfo r6 = (ClientInfo) r5;
        ClientInfo.ClientType r1 = this.clientType;
        if (r1 != null) goto L13;
        if (r6.getClientType() == null) goto L14;
    L21:
        return false;
    L14:
        AndroidClientInfo r2 = this.androidClientInfo;
        AndroidClientInfo r7 = r6.getAndroidClientInfo();
        if (r2 != null) goto L19;
        if (r7 != null) goto L21;
        return true;
    L19:
        if (r2.equals(r7) == false) goto L21;
        return true;
    L13:
        if (r1.equals(r6.getClientType()) == false) goto L21;
    L23:
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    @Nullable
    public AndroidClientInfo getAndroidClientInfo() {
        return this.androidClientInfo;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    @Nullable
    public ClientInfo.ClientType getClientType() {
        return this.clientType;
    }

    public int hashCode() {
        ClientInfo.ClientType r0 = this.clientType;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (r2 ^ 1000003) * 1000003;
        AndroidClientInfo r4 = this.androidClientInfo;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.clientType + ", androidClientInfo=" + this.androidClientInfo + "}";
    }
}
