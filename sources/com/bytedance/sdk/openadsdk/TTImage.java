package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes2.dex */
public class TTImage {
    private double Jd;
    private final int icD;
    private final int pvs;
    private final String vG;

    public TTImage(int r7, int r8, String r9) {
        this(r7, r8, r9, 0.0d);
    }

    public TTImage(int r1, int r2, String r3, double r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    public double getDuration() {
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

    public boolean isValid() {
        if (this.pvs > 0) goto L5;
        return false;
    L5:
        if (this.icD <= 0) goto L14;
        String r0 = this.vG;
        if (r0 != null) goto L9;
        return false;
    L9:
        if (r0.length() <= 0) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }
}
