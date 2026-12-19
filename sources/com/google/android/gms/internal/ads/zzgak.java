package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzgak extends AbstractCollection {
    final /* synthetic */ zzgal zza;

    zzgak(zzgal r1) {
        this.zza = r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzgal r0 = this.zza;
        Map r1 = r0.zzl();
        if (r1 == null) goto L6;
        return r1.values().iterator();
    L6:
        return new zzgae(r0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.zza.size();
    }
}
