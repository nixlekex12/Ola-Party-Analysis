package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaf {
    private final SparseBooleanArray zza;
    private boolean zzb;

    public zzaf() {
        this.zza = new SparseBooleanArray();
    }

    public final zzaf zza(int r3) {
        zzeq.zzf(!this.zzb);
        this.zza.append(r3, true);
        return this;
    }

    public final zzah zzb() {
        zzeq.zzf(!this.zzb);
        this.zzb = true;
        return new zzah(this.zza, null);
    }
}
