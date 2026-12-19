package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzbm {
    private final Object zza;
    private final int zzb;

    zzbm(Object r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzbm) == true) goto L5;
        return false;
    L5:
        zzbm r5 = (zzbm) r4;
        if (this.zza == r5.zza) goto L8;
    L11:
        return false;
    L8:
        if (this.zzb != r5.zzb) goto L11;
        return true;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
