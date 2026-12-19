package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class v6 {
    public final int a;
    public final int b;
    public final String c;

    private v6(int r1, int r2, String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static v6 a(yg r4) {
        r4.g(2);
        int r0 = r4.w();
        int r1 = r0 >> 1;
        int r5 = (r4.w() >> 3) & 31;
        int r6 = r5 | ((r0 & 1) << 5);
        if (r1 == 4) goto L16;
        if (r1 == 5) goto L16;
        if (r1 == 7) goto L16;
        if (r1 != 8) goto L12;
        String r2 = "hev1";
    L17:
        StringBuilder r3 = new StringBuilder();
        r3.append(r2);
        String r7 = ".0";
        r3.append(".0");
        r3.append(r1);
        if (r6 < 10) goto L21;
        r7 = ".";
    L21:
        r3.append(r7);
        r3.append(r6);
        return new v6(r1, r6, r3.toString());
    L12:
        if (r1 != 9) goto L14;
        r2 = "avc3";
        goto L17
    L14:
        return null;
    L16:
        r2 = "dvhe";
        goto L17
    }
}
