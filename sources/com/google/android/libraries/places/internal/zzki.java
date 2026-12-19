package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzki extends zzjq {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    zzki(Object[] r1, int r2, int r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zziy.zza(r3, this.zzc, "index");
        Object r4 = this.zza[(r3 + r3) + this.zzb];
        r4.getClass();
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final boolean zzf() {
        return true;
    }
}
