package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgbe {
    Object[] zza;
    int zzb;
    zzgbd zzc;

    public zzgbe() {
        this(4);
    }

    zzgbe(int r1) {
        this.zza = new Object[r1 + r1];
    }

    private final void zzd(int r3) {
        Object[] r0 = this.zza;
        int r1 = r0.length;
        int r4 = r3 + r3;
        if (r4 <= r1) goto L6;
        this.zza = Arrays.copyOf(r0, zzgaw.zze(r1, r4));
        return;
    }

    public final zzgbe zza(Object r4, Object r5) {
        zzd(this.zzb + 1);
        zzfzz.zzb(r4, r5);
        Object[] r0 = this.zza;
        int r1 = this.zzb;
        int r2 = r1 + r1;
        r0[r2] = r4;
        r0[r2 + 1] = r5;
        this.zzb = r1 + 1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzgbe zzb(Iterable r3) {
        if ((r3 instanceof Collection) == false) goto L5;
        zzd(this.zzb + r3.size());
    L5:
        Iterator r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        Map.Entry r0 = (Map.Entry) r4.next();
        zza(r0.getKey(), r0.getValue());
        goto L7
    L9:
        return this;
    }

    public final zzgbf zzc() {
        zzgbd r0 = this.zzc;
        if (r0 != null) goto L10;
        zzgct r1 = zzgct.zzj(this.zzb, this.zza, this);
        zzgbd r2 = this.zzc;
        if (r2 != null) goto L8;
        return r1;
    L8:
        throw r2.zza();
    L10:
        throw r0.zza();
    }
}
