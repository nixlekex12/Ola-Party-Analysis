package com.google.android.libraries.places.internal;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzkh extends zzju {
    private final transient zzjt zza;
    private final transient zzjq zzb;

    zzkh(zzjt r1, zzjq r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.libraries.places.internal.zzjn, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r2) {
        if (this.zza.get(r2) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzju, com.google.android.libraries.places.internal.zzjn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.zzp(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final int zza(Object[] r2, int r3) {
        return this.zzb.zza(r2, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzju, com.google.android.libraries.places.internal.zzjn
    public final zzjq zzd() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzju, com.google.android.libraries.places.internal.zzjn
    public final zzkn zze() {
        return this.zzb.zzp(0);
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final boolean zzf() {
        throw null;
    }
}
