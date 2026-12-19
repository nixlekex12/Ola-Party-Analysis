package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzah {
    private final SparseBooleanArray zza;

    /* synthetic */ zzah(SparseBooleanArray r1, zzag r2) {
        this.zza = r1;
    }

    public final boolean equals(@Nullable Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzah) == true) goto L8;
        return false;
    L8:
        zzah r7 = (zzah) r6;
        if (zzgd.zza >= 24) goto L22;
        SparseBooleanArray r1 = this.zza;
        SparseBooleanArray r3 = r7.zza;
        if (r1.size() != r3.size()) goto L20;
        int r2 = 0;
    L14:
        if (r2 >= this.zza.size()) goto L19;
        if (zza(r2) != r7.zza(r2)) goto L17;
        r2 = r2 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L20:
        return false;
    L22:
        return this.zza.equals(r7.zza);
    }

    public final int hashCode() {
        if (zzgd.zza >= 24) goto L10;
        int r0 = 0;
        int r1 = this.zza.size();
    L6:
        if (r0 >= this.zza.size()) goto L8;
        r1 = (r1 * 31) + zza(r0);
        r0 = r0 + 1;
        goto L6
    L8:
        return r1;
    L10:
        return this.zza.hashCode();
    }

    public final int zza(int r3) {
        zzeq.zza(r3, 0, this.zza.size());
        return this.zza.keyAt(r3);
    }

    public final int zzb() {
        return this.zza.size();
    }

    public final boolean zzc(int r2) {
        return this.zza.get(r2);
    }
}
