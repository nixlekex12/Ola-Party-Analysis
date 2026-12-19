package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzgaa extends AbstractCollection {
    final Collection zza;
    final zzfyh zzb;

    zzgaa(Collection r1, zzfyh r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object r2) {
        zzfyg.zze(this.zzb.zza(r2));
        return this.zza.add(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection r4) {
        Iterator r0 = r4.iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        Object r1 = r0.next();
        zzfyg.zze(this.zzb.zza(r1));
        goto L4
    L7:
        return this.zza.addAll(r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        zzgbi.zzb(this.zza, this.zzb);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r2) {
        if (zzgab.zza(this.zza, r2) == true) goto L5;
        return false;
    L5:
        return this.zzb.zza(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection r2) {
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        if (contains(r3.next()) == true) goto L4;
        return false;
    L8:
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        zzfyh r0 = this.zzb;
        Iterator r1 = this.zza.iterator();
        zzfyg.zzc(r0, "predicate");
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L15;
        if (r0.zza(r1.next()) == true) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        if (r3 == (-1)) goto L11;
        return false;
    L11:
        return true;
    L15:
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Iterator r0 = this.zza.iterator();
        r0.getClass();
        zzfyh r1 = this.zzb;
        r1.getClass();
        return new zzgbj(r0, r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(@CheckForNull Object r2) {
        if (contains(r2) == true) goto L5;
        return false;
    L5:
        if (this.zza.remove(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection r5) {
        Iterator r0 = this.zza.iterator();
        boolean r1 = false;
    L4:
        if (r0.hasNext() == false) goto L10;
        Object r2 = r0.next();
        if (this.zzb.zza(r2) == false) goto L4;
        if (r5.contains(r2) == false) goto L4;
        r0.remove();
        r1 = true;
        goto L4
    L10:
        return r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection r5) {
        Iterator r0 = this.zza.iterator();
        boolean r1 = false;
    L4:
        if (r0.hasNext() == false) goto L10;
        Object r2 = r0.next();
        if (this.zzb.zza(r2) == false) goto L4;
        if (r5.contains(r2) == true) goto L4;
        r0.remove();
        r1 = true;
        goto L4
    L10:
        return r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        Iterator r0 = this.zza.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r2 = r0.next();
        if (this.zzb.zza(r2) == false) goto L4;
        r1 = r1 + 1;
        goto L4
    L8:
        return r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        Iterator r0 = iterator();
        ArrayList r1 = new ArrayList();
        zzgbm.zzc(r1, r0);
        return r1.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] r3) {
        Iterator r0 = iterator();
        ArrayList r1 = new ArrayList();
        zzgbm.zzc(r1, r0);
        return r1.toArray(r3);
    }
}
