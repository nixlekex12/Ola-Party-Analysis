package com.bytedance.adsdk.lottie.vG;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    public final float icD;
    public final float pvs;
    private final String vG;

    public sUS(String r1, float r2, float r3) {
        this.vG = r1;
        this.icD = r3;
        this.pvs = r2;
    }

    public boolean pvs(String r5) {
        if (this.vG.equalsIgnoreCase(r5) == false) goto L6;
        return true;
    L6:
        if (this.vG.endsWith("\r") == false) goto L10;
        String r0 = this.vG;
        if (r0.substring(0, r0.length() - 1).equalsIgnoreCase(r5) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
