package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfwg {
    @SuppressLint({"RestrictedApi"})
    public static zzfwf zza(Context r3) {
        Context r2 = r3.getApplicationContext();
        if (r2 == null) goto L6;
        r3 = r2;
    L6:
        return new zzfwh(new zzfwn(r3));
    }
}
