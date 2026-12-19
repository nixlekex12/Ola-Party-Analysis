package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzkg extends zzju {
    private final transient zzjt zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    zzkg(zzjt r1, Object[] r2, int r3, int r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
    }

    static /* bridge */ /* synthetic */ int zzi(zzkg r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Object[] zzj(zzkg r0) {
        return r0.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzjn, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r4) {
        if ((r4 instanceof Map.Entry) == false) goto L10;
        Map.Entry r5 = (Map.Entry) r4;
        Object r0 = r5.getKey();
        Object r6 = r5.getValue();
        if (r6 == null) goto L10;
        if (r6.equals(this.zza.get(r0)) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzju, com.google.android.libraries.places.internal.zzjn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzd().zzp(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final int zza(Object[] r2, int r3) {
        return zzd().zza(r2, 0);
    }

    @Override // com.google.android.libraries.places.internal.zzju, com.google.android.libraries.places.internal.zzjn
    public final zzkn zze() {
        return zzd().zzp(0);
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final boolean zzf() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzju
    final zzjq zzh() {
        return new zzkf(this);
    }
}
