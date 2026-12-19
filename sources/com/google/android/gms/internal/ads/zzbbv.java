package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbbv {
    final long zza;
    final String zzb;
    final int zzc;

    zzbbv(long r1, String r3, int r4) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
    }

    public final boolean equals(@Nullable Object r7) {
        if (r7 != null) goto L5;
    L13:
        return false;
    L5:
        if ((r7 instanceof zzbbv) == false) goto L13;
        zzbbv r8 = (zzbbv) r7;
        if (r8.zza != this.zza) goto L13;
        if (r8.zzc != this.zzc) goto L13;
        return true;
    }

    public final int hashCode() {
        return (int) this.zza;
    }
}
