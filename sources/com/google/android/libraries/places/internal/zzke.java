package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzke extends zzjq {
    static final zzjq zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzke(new Object[0], 0);
    }

    zzke(Object[] r1, int r2) {
        this.zzb = r1;
        this.zzc = r2;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zziy.zza(r3, this.zzc, "index");
        Object r4 = this.zzb[r3];
        r4.getClass();
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzjq, com.google.android.libraries.places.internal.zzjn
    final int zza(Object[] r3, int r4) {
        System.arraycopy(this.zzb, 0, r3, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final boolean zzf() {
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final Object[] zzg() {
        return this.zzb;
    }
}
