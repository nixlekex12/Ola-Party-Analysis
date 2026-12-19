package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29912k {
    public static TypedValue A00;
    public static final Object A01 = null;

    static {
        A01 = new Object();
    }

    public static final Drawable A00(Context r4, int r5) {
        if (Build.VERSION.SDK_INT < 21) goto L7;
        return r4.getDrawable(r5);
    L7:
        if (Build.VERSION.SDK_INT >= 16) goto L9;
        Object r3 = A01;
        monitor-enter(r3);
    L19:
        th = move-exception;
        throw th;
    L13:
        if (A00 != null) goto L15;
        A00 = new TypedValue();     // Catch: Throwable -> L19
    L15:
        r4.getResources().getValue(r5, A00, true);     // Catch: Throwable -> L19
        int resolvedId = A00.resourceId;     // Catch: Throwable -> L19
        monitor-exit(r3);     // Catch: Throwable -> L19
        return r4.getResources().getDrawable(resolvedId);
    L9:
        return r4.getResources().getDrawable(r5);
    }
}
