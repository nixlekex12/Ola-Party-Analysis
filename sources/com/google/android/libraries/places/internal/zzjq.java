package com.google.android.libraries.places.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzjq extends zzjn implements List, RandomAccess {
    private static final zzko zza = null;
    public static final /* synthetic */ int zzd = 0;

    static {
        zza = new zzjo(zzke.zza, 0);
    }

    zzjq() {
    }

    static zzjq zzi(Object[] r1, int r2) {
        if (r2 != 0) goto L6;
        return zzke.zza;
    L6:
        return new zzke(r1, r2);
    }

    public static zzjq zzj(Collection r1) {
        if ((r1 instanceof zzjn) == false) goto L8;
        zzjq r2 = ((zzjn) r1).zzd();
        if (r2.zzf() == false) goto L10;
        Object[] r3 = r2.toArray();
        return zzi(r3, r3.length);
    L10:
        return r2;
    L8:
        Object[] r4 = r1.toArray();
        int r0 = r4.length;
        zzka.zza(r4, r0);
        return zzi(r4, r0);
    }

    public static zzjq zzk(Object[] r1) {
        if (r1.length == 0) goto L7;
        Object[] r2 = (Object[]) r1.clone();
        int r0 = r2.length;
        zzka.zza(r2, r0);
        return zzi(r2, r0);
    L7:
        return zzke.zza;
    }

    public static zzjq zzl() {
        return zzke.zza;
    }

    public static zzjq zzm(Object r3) {
        Object[] r1 = {r3};
        zzka.zza(r1, 1);
        return zzi(r1, 1);
    }

    public static zzjq zzn(Object r3, Object r4) {
        Object[] r1 = {r3, r4};
        zzka.zza(r1, 2);
        return zzi(r1, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzjq zzo(Comparator r1, Iterable r2) {
        Object[] r3 = r2.toArray();
        int r0 = r3.length;
        zzka.zza(r3, r0);
        Arrays.sort(r3, r1);
        return zzi(r3, r0);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int r1, Collection r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.places.internal.zzjn, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r1) {
        if (indexOf(r1) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L8;
    L7:
        return false;
    L8:
        List r8 = (List) r7;
        int r2 = size();
        if (r2 != r8.size()) goto L7;
        if ((r8 instanceof RandomAccess) == false) goto L19;
        int r3 = 0;
    L14:
        if (r3 >= r2) goto L39;
        if (zziu.zza(get(r3), r8.get(r3)) == false) goto L7;
        r3 = r3 + 1;
        goto L14
    L39:
        return true;
    L19:
        Iterator r4 = iterator();
        Iterator r9 = r8.iterator();
    L21:
        if (r4.hasNext() == false) goto L29;
        if (r9.hasNext() == false) goto L7;
        if (zziu.zza(r4.next(), r9.next()) == true) goto L21;
    L29:
        if (r9.hasNext() == true) goto L7;
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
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

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object r5) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        int r1 = size();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L14;
        if (r5.equals(get(r2)) == true) goto L11;
        r2 = r2 + 1;
        goto L6
    L11:
        return r2;
    L14:
        return -1;
    }

    @Override // com.google.android.libraries.places.internal.zzjn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzp(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object r4) {
        if (r4 != null) goto L5;
        return -1;
    L5:
        int r1 = size() - 1;
    L6:
        if (r1 < 0) goto L14;
        if (r4.equals(get(r1)) == true) goto L11;
        r1 = r1 - 1;
        goto L6
    L11:
        return r1;
    L14:
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return zzp(0);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r1) {
        return zzp(r1);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    public /* bridge */ /* synthetic */ List subList(int r1, int r2) {
        return zzh(r1, r2);
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    int zza(Object[] r3, int r4) {
        int r5 = size();
        int r0 = 0;
    L3:
        if (r0 >= r5) goto L5;
        r3[r0] = get(r0);
        r0 = r0 + 1;
        goto L3
    L5:
        return r5;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    @Deprecated
    public final zzjq zzd() {
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    public final zzkn zze() {
        return zzp(0);
    }

    public zzjq zzh(int r2, int r3) {
        zziy.zzi(r2, r3, size());
        int r4 = r3 - r2;
        if (r4 != size()) goto L5;
        return this;
    L5:
        if (r4 != 0) goto L9;
        return zzke.zza;
    L9:
        return new zzjp(this, r2, r4);
    }

    public final zzko zzp(int r3) {
        zziy.zzb(r3, size(), "index");
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzjo(this, r3);
    }
}
