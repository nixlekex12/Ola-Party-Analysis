package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpj {

    @SuppressLint({"StaticFieldLeak"})
    private static final zzfpj zza = null;
    private Context zzb;

    static {
        zza = new zzfpj();
    }

    private zzfpj() {
    }

    public static zzfpj zzb() {
        return zza;
    }

    public final Context zza() {
        return this.zzb;
    }

    public final void zzc(Context r1) {
        if (r1 == null) goto L4;
        Context r2 = r1.getApplicationContext();
    L5:
        this.zzb = r2;
        return;
    L4:
        r2 = null;
        goto L5
    }
}
