package com.bytedance.sdk.open.tiktok;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_TikTokConfig extends TikTokConfig {
    private final String clientKey;

    /* JADX INFO: renamed from: com.bytedance.sdk.open.tiktok.AutoValue_TikTokConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends TikTokConfig.Builder {
        private String clientKey;

        Builder() {
        }

        @Override // com.bytedance.sdk.open.tiktok.TikTokConfig.Builder
        public TikTokConfig build() {
            String r1 = "";
            if (this.clientKey != null) goto L6;
            r1 = " clientKey";
        L6:
            if (r1.isEmpty() == false) goto L10;
            return new AutoValue_TikTokConfig(this.clientKey, null);
        L10:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.bytedance.sdk.open.tiktok.TikTokConfig.Builder
        public TikTokConfig.Builder clientKey(String r2) {
            if (r2 == null) goto L6;
            this.clientKey = r2;
            return this;
        L6:
            throw new NullPointerException("Null clientKey");
        }
    }

    private AutoValue_TikTokConfig(String r1) {
        this.clientKey = r1;
    }

    /* synthetic */ AutoValue_TikTokConfig(String r1, AnonymousClass1 r2) {
        this(r1);
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof TikTokConfig) == true) goto L8;
        return false;
    L8:
        return this.clientKey.equals(((TikTokConfig) r2).getClientKey());
    }

    @Override // com.bytedance.sdk.open.tiktok.TikTokConfig
    public String getClientKey() {
        return this.clientKey;
    }

    public int hashCode() {
        return this.clientKey.hashCode() ^ 1000003;
    }

    public String toString() {
        return "TikTokConfig{clientKey=" + this.clientKey + "}";
    }
}
