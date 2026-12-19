package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzgqt {
    private final Class zza;
    private final zzgze zzb;

    /* synthetic */ zzgqt(Class r1, zzgze r2, zzgqs r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgqt) == true) goto L5;
        return false;
    L5:
        zzgqt r5 = (zzgqt) r4;
        if (r5.zza.equals(this.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (r5.zzb.equals(this.zzb) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        zzgze r0 = this.zzb;
        return this.zza.getSimpleName() + ", object identifier: " + String.valueOf(r0);
    }
}
