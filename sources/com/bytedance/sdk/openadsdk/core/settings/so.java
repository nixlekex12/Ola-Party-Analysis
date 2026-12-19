package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class so implements Comparable<so> {
    private final int Jd;
    private String NB;
    private final String icD;
    private final String pvs;
    private final int sUS;
    private final String so;
    private final int vG;
    private final int yiw;

    public so(String r1, String r2, int r3, int r4, String r5, int r6, int r7, String r8) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
        if (TextUtils.isEmpty(r5) == false) goto L5;
        this.NB = "0";
    L5:
        this.sUS = r6;
        this.yiw = r7;
        this.so = r8;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(so r1) {
        return pvs(r1);
    }

    public int pvs() {
        return this.sUS;
    }

    public int pvs(so r3) {
        if (this.sUS >= r3.pvs()) goto L7;
        return -1;
    L7:
        if (this.sUS != r3.pvs()) goto L10;
        return 0;
    L10:
        return 1;
    }
}
