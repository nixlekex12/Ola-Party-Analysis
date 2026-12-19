package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzgqv {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzgqv(Class r1, Class r2, zzgqu r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgqv) == true) goto L5;
        return false;
    L5:
        zzgqv r5 = (zzgqv) r4;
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
        Class r0 = this.zzb;
        return this.zza.getSimpleName() + " with serialization type: " + r0.getSimpleName();
    }
}
