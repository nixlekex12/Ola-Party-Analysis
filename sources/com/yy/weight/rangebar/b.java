package com.yy.weight.rangebar;

/* JADX INFO: loaded from: classes10.dex */
class b {
    static float a(float r1, float r2, float r3) {
        if (r1 >= r2) goto L6;
        return r2;
    L6:
        return Math.min(r1, r3);
    }

    static int b(int r0, int r1, int r2) {
        if (r0 >= r1) goto L5;
        return r1;
    L5:
        return Math.min(r0, r2);
    }
}
