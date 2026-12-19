package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzfzs extends AbstractCollection {
    final Object zza;
    Collection zzb;

    @CheckForNull
    final zzfzs zzc;

    @CheckForNull
    final Collection zzd;
    final /* synthetic */ zzfzv zze;

    zzfzs(zzfzv r1, Object r2, @CheckForNull Collection r3, zzfzs r4) {
        this.zze = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        if (r4 != null) goto L5;
        Collection r5 = null;
    L6:
        this.zzd = r5;
        return;
    L5:
        r5 = r4.zzb;
        goto L6
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object r5) {
        zzb();
        boolean r0 = this.zzb.isEmpty();
        boolean r6 = this.zzb.add(r5);
        if (r6 == false) goto L8;
        zzfzv r1 = this.zze;
        zzfzv.zzn(r1, zzfzv.zzd(r1) + 1);
        if (r0 == false) goto L8;
        zza();
        return true;
    L8:
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection r5) {
        if (r5.isEmpty() == false) goto L6;
        return false;
    L6:
        int r0 = size();
        boolean r6 = this.zzb.addAll(r5);
        if (r6 == false) goto L12;
        int r1 = this.zzb.size();
        zzfzv r2 = this.zze;
        int r3 = zzfzv.zzd(r2);
        zzfzv.zzn(r2, r3 + (r1 - r0));
        if (r0 != 0) goto L13;
        zza();
        return true;
    L13:
        return r6;
    L12:
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int r0 = size();
        if (r0 != 0) goto L5;
        return;
    L5:
        this.zzb.clear();
        zzfzv r1 = this.zze;
        zzfzv.zzn(r1, zzfzv.zzd(r1) - r0);
        zzc();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r2) {
        zzb();
        return this.zzb.contains(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection r2) {
        zzb();
        return this.zzb.containsAll(r2);
    }

    @Override // java.util.Collection
    public final boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L5;
        return true;
    L5:
        zzb();
        return this.zzb.equals(r2);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.zzb.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new zzfzr(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(@CheckForNull Object r3) {
        zzb();
        boolean r4 = this.zzb.remove(r3);
        if (r4 == false) goto L5;
        zzfzv r0 = this.zze;
        zzfzv.zzn(r0, zzfzv.zzd(r0) - 1);
        zzc();
    L5:
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection r4) {
        if (r4.isEmpty() == false) goto L6;
        return false;
    L6:
        int r0 = size();
        boolean r5 = this.zzb.removeAll(r4);
        if (r5 == false) goto L9;
        int r1 = this.zzb.size();
        zzfzv r2 = this.zze;
        int r3 = r1 - r0;
        zzfzv.zzn(r2, zzfzv.zzd(r2) + r3);
        zzc();
    L9:
        return r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection r4) {
        r4.getClass();
        int r0 = size();
        boolean r5 = this.zzb.retainAll(r4);
        if (r5 == false) goto L5;
        int r1 = this.zzb.size();
        zzfzv r2 = this.zze;
        int r3 = r1 - r0;
        zzfzv.zzn(r2, zzfzv.zzd(r2) + r3);
        zzc();
    L5:
        return r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.zzb.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.zzb.toString();
    }

    final void zza() {
        zzfzs r0 = this.zzc;
        if (r0 == null) goto L6;
        r0.zza();
        return;
    L6:
        zzfzv r1 = this.zze;
        Object r2 = this.zza;
        zzfzv.zzi(r1).put(r2, this.zzb);
    }

    final void zzb() {
        zzfzs r0 = this.zzc;
        if (r0 == null) goto L10;
        r0.zzb();
        zzfzs r1 = this.zzc;
        Collection r2 = this.zzd;
        if (r1.zzb != r2) goto L8;
        return;
    L8:
        throw new ConcurrentModificationException();
    L10:
        if (this.zzb.isEmpty() == false) goto L15;
        zzfzv r3 = this.zze;
        Object r4 = this.zza;
        Collection r5 = (Collection) zzfzv.zzi(r3).get(r4);
        if (r5 == null) goto L16;
        this.zzb = r5;
        return;
    L16:
        return;
    }

    final void zzc() {
        zzfzs r0 = this.zzc;
        if (r0 == null) goto L7;
        r0.zzc();
        return;
    L7:
        if (this.zzb.isEmpty() == false) goto L10;
        zzfzv r1 = this.zze;
        Object r2 = this.zza;
        zzfzv.zzi(r1).remove(r2);
        return;
    }
}
