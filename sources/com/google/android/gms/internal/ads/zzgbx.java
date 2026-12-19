package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgbx extends AbstractCollection {
    final Map zza;

    zzgbx(Map r1) {
        this.zza = r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.zza.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r2) {
        return this.zza.containsValue(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.zza.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new zzgbu(this.zza.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(@CheckForNull Object r4) {
        return super.remove(r4);
    L4:
        Iterator r0 = this.zza.entrySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        Map.Entry r1 = (Map.Entry) r0.next();
        if (zzfya.zza(r4, r1.getValue()) == false) goto L6;
        this.zza.remove(r1.getKey());
        return true;
    L11:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection r5) {
        r5.getClass();
        return super.removeAll(r5);
    L5:
        HashSet r0 = new HashSet();
        Iterator r1 = this.zza.entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        Map.Entry r2 = (Map.Entry) r1.next();
        if (r5.contains(r2.getValue()) == false) goto L7;
        r0.add(r2.getKey());
        goto L7
    L12:
        return this.zza.keySet().removeAll(r0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection r5) {
        r5.getClass();
        return super.retainAll(r5);
    L5:
        HashSet r0 = new HashSet();
        Iterator r1 = this.zza.entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        Map.Entry r2 = (Map.Entry) r1.next();
        if (r5.contains(r2.getValue()) == false) goto L7;
        r0.add(r2.getKey());
        goto L7
    L12:
        return this.zza.keySet().retainAll(r0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.zza.size();
    }
}
