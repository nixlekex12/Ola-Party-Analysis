package com.bytedance.sdk.openadsdk.api.nativeAd;

/* JADX INFO: loaded from: classes2.dex */
public class PAGImageItem {
    private float Jd;
    private final int icD;
    private final int pvs;
    private final String vG;

    public PAGImageItem(int r2, int r3, String r4) {
        this(r2, r3, r4, 0.0f);
    }

    public PAGImageItem(int r1, int r2, String r3, float r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    public float getDuration() {
        return this.Jd;
    }

    public int getHeight() {
        return this.pvs;
    }

    public String getImageUrl() {
        return this.vG;
    }

    public int getWidth() {
        return this.icD;
    }
}
