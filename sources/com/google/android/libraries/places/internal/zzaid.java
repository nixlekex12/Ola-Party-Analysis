package com.google.android.libraries.places.internal;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzaid extends AbstractSet {
    final /* synthetic */ zzaif zza;

    /* synthetic */ zzaid(zzaif r1, zzaic r2) {
        this.zza = r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        Map.Entry r4 = (Map.Entry) r3;
        if (contains(r4) == true) goto L6;
        this.zza.zze((Comparable) r4.getKey(), r4.getValue());
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r4) {
        Map.Entry r5 = (Map.Entry) r4;
        Object r0 = this.zza.get(r5.getKey());
        Object r6 = r5.getValue();
        if (r0 == r6) goto L9;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.equals(r6) == true) goto L9;
        return false;
    L9:
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzaib(this.zza, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object r2) {
        Map.Entry r3 = (Map.Entry) r2;
        if (contains(r3) == false) goto L6;
        this.zza.remove(r3.getKey());
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }
}
