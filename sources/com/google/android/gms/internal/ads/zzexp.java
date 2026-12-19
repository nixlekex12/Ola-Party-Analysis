package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexp implements zzexw {
    private final boolean zza;

    zzexp(@Nullable zzfeo r1) {
        if (r1 == null) goto L5;
        boolean r2 = true;
    L6:
        this.zza = r2;
        return;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 36;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        if (this.zza == false) goto L5;
        zzexv r0 = new zzexo();
    L7:
        return zzgft.zzh(r0);
    L5:
        r0 = null;
        goto L7
    }
}
