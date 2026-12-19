package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class no {
    public final boolean a;
    public final String b;
    public final ro.a c;
    public final int d;
    public final byte[] e;

    public no(boolean r4, String r5, int r6, byte[] r7, int r8, int r9, byte[] r10) {
        boolean r0 = true;
        if (r6 != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r10 == null) goto L9;
        r0 = false;
    L9:
        a1.a(r0 ^ r2);
        this.a = r4;
        this.b = r5;
        this.d = r6;
        this.e = r10;
        this.c = new ro.a(a(r5), r7, r8, r9);
        return;
    L5:
        r2 = false;
        goto L6
    }

    private static int a(String r4) {
        if (r4 != null) goto L5;
        return 1;
    L5:
        byte r1 = -1;
        switch(r4.hashCode()) {
            case 3046605: goto L21;
            case 3046671: goto L17;
            case 3049879: goto L13;
            case 3049895: goto L9;
            default: goto L24;
        };
    L24:
        switch(r1) {
            case 0: goto L27;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L26;
            default: goto L25;
        };
    L25:
        kc.d("TrackEncryptionBox", "Unsupported protection scheme type '" + r4 + "'. Assuming AES-CTR crypto mode.");
    L26:
        return 1;
    L27:
        return 2;
    L9:
        if (r4.equals("cens") == false) goto L24;
        r1 = 3;
        goto L24
    L13:
        if (r4.equals("cenc") == false) goto L24;
        r1 = 2;
        goto L24
    L17:
        if (r4.equals("cbcs") == false) goto L24;
        r1 = 1;
        goto L24
    L21:
        if (r4.equals("cbc1") == false) goto L24;
        r1 = 0;
        goto L24
    }
}
