package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgzl extends AbstractList implements zzhca {
    private boolean zza;

    zzgzl(boolean r1) {
        this.zza = r1;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r1, Object r2) {
        zzdJ();
        super.add(r1, r2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r1) {
        zzdJ();
        return super.add(r1);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r1, Collection r2) {
        zzdJ();
        return super.addAll(r1, r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r1) {
        zzdJ();
        return super.addAll(r1);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        zzdJ();
        super.clear();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L9;
        return false;
    L9:
        if ((r7 instanceof RandomAccess) == false) goto L11;
        List r8 = (List) r7;
        int r1 = size();
        if (r1 != r8.size()) goto L21;
        int r3 = 0;
    L15:
        if (r3 >= r1) goto L20;
        if (get(r3).equals(r8.get(r3)) == false) goto L18;
        r3 = r3 + 1;
        goto L15
    L18:
        return false;
    L20:
        return true;
    L21:
        return false;
    L11:
        return super.equals(r7);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r0 = size();
        int r1 = 1;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1 = (r1 * 31) + get(r2).hashCode();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int r1) {
        zzdJ();
        return super.remove(r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object r2) {
        zzdJ();
        int r3 = indexOf(r2);
        if (r3 != (-1)) goto L6;
        return false;
    L6:
        remove(r3);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection r1) {
        zzdJ();
        return super.removeAll(r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection r1) {
        zzdJ();
        return super.retainAll(r1);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int r1, Object r2) {
        zzdJ();
        return super.set(r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final void zzb() {
        if (this.zza == false) goto L6;
        this.zza = false;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final boolean zzc() {
        return this.zza;
    }

    protected final void zzdJ() {
        if (this.zza == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }
}
