package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes.dex */
final class vk {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    private vk(int r1, int r2, int r3, int r4, int r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public static vk a(String r9) {
        a1.a(r9.startsWith("Format:"));
        String[] r10 = TextUtils.split(r9.substring(7), ",");
        int r2 = 0;
        int r4 = -1;
        int r5 = -1;
        int r6 = -1;
        int r7 = -1;
    L4:
        if (r2 >= r10.length) goto L31;
        String r3 = Ascii.toLowerCase(r10[r2].trim());
        r3.hashCode();
        switch(r3.hashCode()) {
            case 100571: goto L21;
            case 3556653: goto L17;
            case 109757538: goto L13;
            case 109780401: goto L9;
            default: goto L7;
        };
    L7:
        byte r8 = -1;
    L24:
        switch(r8) {
            case 0: goto L29;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L26;
            default: goto L30;
        };
    L26:
        r6 = r2;
        goto L30
    L27:
        r4 = r2;
        goto L30
    L28:
        r7 = r2;
        goto L30
    L29:
        r5 = r2;
    L30:
        r2 = r2 + 1;
        goto L4
    L9:
        if (r3.equals("style") == false) goto L7;
        r8 = 3;
        goto L24
    L13:
        if (r3.equals("start") == false) goto L7;
        r8 = 2;
        goto L24
    L17:
        if (r3.equals("text") == false) goto L7;
        r8 = 1;
        goto L24
    L21:
        if (r3.equals("end") == false) goto L7;
        r8 = 0;
        goto L24
    L31:
        if (r4 == (-1)) goto L35;
        if (r5 == (-1)) goto L35;
        if (r7 == (-1)) goto L35;
        return new vk(r4, r5, r6, r7, r10.length);
    L35:
        return null;
    }
}
