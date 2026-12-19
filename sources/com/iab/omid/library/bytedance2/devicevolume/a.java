package com.iab.omid.library.bytedance2.devicevolume;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public a() {
    }

    public float a(int r2, int r3) {
        if (r3 <= 0) goto L8;
        if (r2 <= 0) goto L11;
        float r4 = r2 / r3;
        if (r4 <= 1.0f) goto L10;
        return 1.0f;
    L10:
        return r4;
    L11:
        return 0.0f;
    L8:
        return 0.0f;
    }
}
