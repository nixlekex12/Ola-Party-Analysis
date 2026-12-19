package com.applovin.impl;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;

/* JADX INFO: loaded from: classes.dex */
public final class v2 {
    public static final v2 g = null;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Typeface f;

    static {
        g = new v2(-1, -16777216, 0, 0, -1, null);
    }

    public v2(int r1, int r2, int r3, int r4, int r5, Typeface r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    public static v2 a(CaptioningManager.CaptionStyle r2) {
        if (yp.a < 21) goto L7;
        return c(r2);
    L7:
        return b(r2);
    }

    private static v2 b(CaptioningManager.CaptionStyle r8) {
        return new v2(r8.foregroundColor, r8.backgroundColor, 0, r8.edgeType, r8.edgeColor, r8.getTypeface());
    }

    private static v2 c(CaptioningManager.CaptionStyle r8) {
        if (r8.hasForegroundColor() == false) goto L5;
        int r0 = r8.foregroundColor;
    L6:
        int r1 = r0;
        if (r8.hasBackgroundColor() == false) goto L9;
        int r2 = r8.backgroundColor;
    L10:
        int r3 = r2;
        if (r8.hasWindowColor() == false) goto L13;
        int r4 = r8.windowColor;
    L14:
        int r5 = r4;
        if (r8.hasEdgeType() == false) goto L17;
        int r6 = r8.edgeType;
    L18:
        int r7 = r6;
        if (r8.hasEdgeColor() == false) goto L21;
        int r9 = r8.edgeColor;
    L23:
        return new v2(r1, r3, r5, r7, r9, r8.getTypeface());
    L21:
        r9 = g.e;
        goto L23
    L17:
        r6 = g.d;
        goto L18
    L13:
        r4 = g.c;
        goto L14
    L9:
        r2 = g.b;
        goto L10
    L5:
        r0 = g.a;
        goto L6
    }
}
