package com.google.android.libraries.places.internal;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzkf extends zzjq {
    final /* synthetic */ zzkg zza;

    zzkf(zzkg r1) {
        this.zza = r1;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        zziy.zza(r3, zzkg.zzi(this.zza), "index");
        zzkg r0 = this.zza;
        int r4 = r3 + r3;
        Object r1 = zzkg.zzj(r0)[r4];
        r1.getClass();
        Object r5 = zzkg.zzj(r0)[r4 + 1];
        r5.getClass();
        return new AbstractMap.SimpleImmutableEntry(r1, r5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zzkg.zzi(this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    public final boolean zzf() {
        return true;
    }
}
