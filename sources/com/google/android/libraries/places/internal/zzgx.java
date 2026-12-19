package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgx {
    private final Context zza;

    public zzgx(Context r2) {
        zziy.zzc(r2, "Context must not be null.");
        this.zza = r2;
    }

    public final zzjt zza() {
        String r0 = this.zza.getPackageName();
        String r1 = zzgm.zza(this.zza.getPackageManager(), r0);
        zzjs r2 = new zzjs();
        if (r0 == null) goto L5;
        r2.zza("X-Android-Package", r0);
    L5:
        if (r1 == null) goto L8;
        r2.zza("X-Android-Cert", r1);
    L8:
        return r2.zzb();
    }
}
