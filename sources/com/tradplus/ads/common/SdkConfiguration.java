package com.tradplus.ads.common;

/* JADX INFO: loaded from: classes4.dex */
public class SdkConfiguration {
    private final String mAdUnitId;

    /* JADX INFO: renamed from: com.tradplus.ads.common.SdkConfiguration$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private String adUnitId;

        public Builder(String r1) {
            this.adUnitId = r1;
        }

        public SdkConfiguration build() {
            return new SdkConfiguration(this.adUnitId, null);
        }
    }

    private SdkConfiguration(String r1) {
        Preconditions.checkNotNull(r1);
        this.mAdUnitId = r1;
    }

    /* synthetic */ SdkConfiguration(String r1, AnonymousClass1 r2) {
        this(r1);
    }

    public String getAdUnitId() {
        return this.mAdUnitId;
    }
}
