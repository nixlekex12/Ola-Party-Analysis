package com.iab.omid.library.tradplus.devicevolume;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public a() {
    }

    public float a(int r2, int r3) {
        if (r3 <= 0) goto L9;
        if (r2 <= 0) goto L12;
        float r4 = r2 / r3;
        if (r4 <= 1.0f) goto L11;
        return 1.0f;
    L11:
        return r4;
    L12:
        return 0.0f;
    L9:
        return 0.0f;
    }
}
