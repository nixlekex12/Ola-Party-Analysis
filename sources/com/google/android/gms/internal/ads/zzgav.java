package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
class zzgav extends zzgaw {
    Object[] zza;
    int zzb;
    boolean zzc;

    zzgav(int r1) {
        this.zza = new Object[r1];
    }

    private final void zzf(int r4) {
        Object[] r0 = this.zza;
        int r1 = r0.length;
        if (r1 >= r4) goto L8;
        this.zza = Arrays.copyOf(r0, zzgaw.zze(r1, r4));
    L5:
        this.zzc = false;
        return;
    L8:
        if (this.zzc == false) goto L10;
        this.zza = (Object[]) r0.clone();
        goto L5
    }

    public final zzgav zza(Object r4) {
        r4.getClass();
        zzf(this.zzb + 1);
        Object[] r0 = this.zza;
        int r1 = this.zzb;
        this.zzb = r1 + 1;
        r0[r1] = r4;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgaw
    public /* bridge */ /* synthetic */ zzgaw zzb(Object r1) {
        throw null;
    }

    public final zzgaw zzc(Iterable r4) {
        if ((r4 instanceof Collection) == false) goto L9;
        Collection r0 = (Collection) r4;
        zzf(this.zzb + r0.size());
        if ((r0 instanceof zzgax) == false) goto L9;
        this.zzb = ((zzgax) r0).zza(this.zza, this.zzb);
        return this;
    L9:
        Iterator r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L13;
        zzb(r5.next());
        goto L11
    L13:
        return this;
    }

    final void zzd(Object[] r4, int r5) {
        zzgcm.zzb(r4, 2);
        zzf(this.zzb + 2);
        System.arraycopy(r4, 0, this.zza, this.zzb, 2);
        this.zzb += 2;
    }
}
