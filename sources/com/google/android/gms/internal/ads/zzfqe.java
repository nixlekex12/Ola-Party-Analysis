package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqe {
    public static String zza(View r2) {
        if (r2.isAttachedToWindow() == false) goto L21;
        int r0 = r2.getVisibility();
        if (r0 != 8) goto L9;
        return "viewGone";
    L9:
        if (r0 != 4) goto L12;
        return "viewInvisible";
    L12:
        if (r0 == 0) goto L16;
        return "viewNotVisible";
    L16:
        if (r2.getAlpha() != 0.0f) goto L19;
        return "viewAlphaZero";
    L19:
        return null;
    L21:
        return "notAttached";
    }
}
