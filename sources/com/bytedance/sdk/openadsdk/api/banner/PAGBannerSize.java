package com.bytedance.sdk.openadsdk.api.banner;

/* JADX INFO: loaded from: classes2.dex */
public final class PAGBannerSize {
    public static final PAGBannerSize BANNER_W_300_H_250 = null;
    public static final PAGBannerSize BANNER_W_320_H_50 = null;
    public static final PAGBannerSize BANNER_W_728_H_90 = null;
    private final int icD;
    private final int pvs;

    static {
        BANNER_W_320_H_50 = new PAGBannerSize(320, 50);
        BANNER_W_300_H_250 = new PAGBannerSize(300, 250);
        BANNER_W_728_H_90 = new PAGBannerSize(728, 90);
    }

    public PAGBannerSize(int r1, int r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public int getHeight() {
        return this.icD;
    }

    public int getWidth() {
        return this.pvs;
    }
}
