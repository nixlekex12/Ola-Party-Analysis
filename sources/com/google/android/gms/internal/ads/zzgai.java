package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgai extends AbstractSet {
    final /* synthetic */ zzgal zza;

    zzgai(zzgal r1) {
        this.zza = r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object r2) {
        return this.zza.containsKey(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzgal r0 = this.zza;
        Map r1 = r0.zzl();
        if (r1 == null) goto L6;
        return r1.keySet().iterator();
    L6:
        return new zzgac(r0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object r2) {
        Map r0 = this.zza.zzl();
        if (r0 == null) goto L6;
        return r0.keySet().remove(r2);
    L6:
        if (zzgal.zzh(this.zza, r2) != zzgal.zzk()) goto L9;
        return false;
    L9:
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }
}
