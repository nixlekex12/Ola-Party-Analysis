package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgcn implements Comparator {
    protected zzgcn() {
    }

    public static zzgcn zzb(Comparator r1) {
        return new zzgan(r1);
    }

    public static zzgcn zzc() {
        return zzgcl.zza;
    }

    @Override // java.util.Comparator
    public abstract int compare(Object r1, Object r2);

    public zzgcn zza() {
        return new zzgcw(this);
    }
}
