package com.applovin.impl;

import android.text.Spannable;

/* JADX INFO: loaded from: classes.dex */
public abstract class mk {
    public static void a(Spannable r5, Object r6, int r7, int r8, int r9) {
        Object[] r0 = r5.getSpans(r7, r8, r6.getClass());
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L12;
        Object r3 = r0[r2];
        if (r5.getSpanStart(r3) != r7) goto L11;
        if (r5.getSpanEnd(r3) != r8) goto L11;
        if (r5.getSpanFlags(r3) != r9) goto L11;
        r5.removeSpan(r3);
    L11:
        r2 = r2 + 1;
        goto L3
    L12:
        r5.setSpan(r6, r7, r8, r9);
    }
}
