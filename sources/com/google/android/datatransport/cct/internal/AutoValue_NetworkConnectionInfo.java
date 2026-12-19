package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_NetworkConnectionInfo extends NetworkConnectionInfo {
    private final NetworkConnectionInfo.MobileSubtype mobileSubtype;
    private final NetworkConnectionInfo.NetworkType networkType;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.AutoValue_NetworkConnectionInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends NetworkConnectionInfo.Builder {
        private NetworkConnectionInfo.MobileSubtype mobileSubtype;
        private NetworkConnectionInfo.NetworkType networkType;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        public NetworkConnectionInfo build() {
            return new AutoValue_NetworkConnectionInfo(this.networkType, this.mobileSubtype, null);
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        public NetworkConnectionInfo.Builder setMobileSubtype(@Nullable NetworkConnectionInfo.MobileSubtype r1) {
            this.mobileSubtype = r1;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        public NetworkConnectionInfo.Builder setNetworkType(@Nullable NetworkConnectionInfo.NetworkType r1) {
            this.networkType = r1;
            return this;
        }
    }

    private AutoValue_NetworkConnectionInfo(@Nullable NetworkConnectionInfo.NetworkType r1, @Nullable NetworkConnectionInfo.MobileSubtype r2) {
        this.networkType = r1;
        this.mobileSubtype = r2;
    }

    /* synthetic */ AutoValue_NetworkConnectionInfo(NetworkConnectionInfo.NetworkType r1, NetworkConnectionInfo.MobileSubtype r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NetworkConnectionInfo) == false) goto L23;
        NetworkConnectionInfo r6 = (NetworkConnectionInfo) r5;
        NetworkConnectionInfo.NetworkType r1 = this.networkType;
        if (r1 != null) goto L13;
        if (r6.getNetworkType() == null) goto L14;
    L21:
        return false;
    L14:
        NetworkConnectionInfo.MobileSubtype r2 = this.mobileSubtype;
        NetworkConnectionInfo.MobileSubtype r7 = r6.getMobileSubtype();
        if (r2 != null) goto L19;
        if (r7 != null) goto L21;
        return true;
    L19:
        if (r2.equals(r7) == false) goto L21;
        return true;
    L13:
        if (r1.equals(r6.getNetworkType()) == false) goto L21;
    L23:
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    @Nullable
    public NetworkConnectionInfo.MobileSubtype getMobileSubtype() {
        return this.mobileSubtype;
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    @Nullable
    public NetworkConnectionInfo.NetworkType getNetworkType() {
        return this.networkType;
    }

    public int hashCode() {
        NetworkConnectionInfo.NetworkType r0 = this.networkType;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (r2 ^ 1000003) * 1000003;
        NetworkConnectionInfo.MobileSubtype r4 = this.mobileSubtype;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.networkType + ", mobileSubtype=" + this.mobileSubtype + "}";
    }
}
