package com.google.android.libraries.places.internal;

import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.viewmodel.CreationExtras;

/* JADX INFO: loaded from: classes3.dex */
public final class zzib implements f0.b {
    private final zzhq zza;
    private final zzig zzb;
    private final zzih zzc;

    public zzib(zzhq r1, zzig r2, zzih r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // androidx.lifecycle.f0.b
    public final d0 create(Class r5) {
        if (r5 != zzid.class) goto L5;
        boolean r6 = true;
    L6:
        zziy.zze(r6, "This factory can only be used to instantiate its enclosing class.");
        return new zzid(this.zza, this.zzb, this.zzc, null);
    L5:
        r6 = false;
        goto L6
    }

    public final d0 create(Class r1, CreationExtras r2) {
        return create(r1);
    }
}
