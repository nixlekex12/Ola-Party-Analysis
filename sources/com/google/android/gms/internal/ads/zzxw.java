package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzxw {
    public final long zza;
    public final long zzb;

    public zzxw(long r1, long r3) {
        this.zza = r1;
        this.zzb = r3;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzxw) == true) goto L8;
        return false;
    L8:
        zzxw r9 = (zzxw) r8;
        if (this.zza == r9.zza) goto L11;
    L13:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L13;
        return true;
    }

    public final int hashCode() {
        int r1 = (int) this.zza;
        return (r1 * 31) + ((int) this.zzb);
    }
}
