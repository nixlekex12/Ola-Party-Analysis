package com.google.android.gms.internal.ads;

import android.text.Spannable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeo {
    public static void zza(Spannable r5, Object r6, int r7, int r8, int r9) {
        Object[] r10 = r5.getSpans(r7, r8, r6.getClass());
        int r0 = r10.length;
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L13;
        Object r3 = r10[r1];
        if (r5.getSpanStart(r3) != r7) goto L12;
        if (r5.getSpanEnd(r3) != r8) goto L12;
        if (r5.getSpanFlags(r3) != 33) goto L12;
        r5.removeSpan(r3);
    L12:
        r1 = r1 + 1;
        goto L4
    L13:
        r5.setSpan(r6, r7, r8, 33);
    }
}
