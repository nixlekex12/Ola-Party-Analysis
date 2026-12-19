package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgbc<E> extends zzgax<E> implements List<E>, RandomAccess {
    private static final zzgdj zza = null;
    public static final /* synthetic */ int zzd = 0;

    static {
        zza = new zzgba(zzgco.zza, 0);
    }

    zzgbc() {
    }

    public static zzgaz zzi(int r1) {
        return new zzgaz(r1);
    }

    static zzgbc zzj(Object[] r1, int r2) {
        if (r2 != 0) goto L6;
        return zzgco.zza;
    L6:
        return new zzgco(r1, r2);
    }

    public static zzgbc zzk(Collection r1) {
        if ((r1 instanceof zzgax) == false) goto L8;
        zzgbc r2 = ((zzgax) r1).zzd();
        if (r2.zzf() == false) goto L10;
        Object[] r3 = r2.toArray();
        return zzj(r3, r3.length);
    L10:
        return r2;
    L8:
        Object[] r4 = r1.toArray();
        int r0 = r4.length;
        zzgcm.zzb(r4, r0);
        return zzj(r4, r0);
    }

    public static zzgbc zzl(Object[] r1) {
        if (r1.length == 0) goto L7;
        Object[] r2 = (Object[]) r1.clone();
        int r0 = r2.length;
        zzgcm.zzb(r2, r0);
        return zzj(r2, r0);
    L7:
        return zzgco.zza;
    }

    public static zzgbc zzm() {
        return zzgco.zza;
    }

    public static zzgbc zzn(Object r3) {
        Object[] r1 = {r3};
        zzgcm.zzb(r1, 1);
        return zzj(r1, 1);
    }

    public static zzgbc zzo(Object r3, Object r4) {
        Object[] r1 = {r3, r4};
        zzgcm.zzb(r1, 2);
        return zzj(r1, 2);
    }

    public static zzgbc zzp(Object r3, Object r4, Object r5) {
        Object[] r1 = {r3, r4, r5};
        zzgcm.zzb(r1, 3);
        return zzj(r1, 3);
    }

    public static zzgbc zzq(Object r3, Object r4, Object r5, Object r6, Object r7) {
        Object[] r1 = {r3, r4, r5, r6, r7};
        zzgcm.zzb(r1, 5);
        return zzj(r1, 5);
    }

    public static zzgbc zzr(Object r0, Object r1, Object r2, Object r3, Object r4, Object r5) {
        Object[] r6 = {"3010", "3008", "1005", "1009", "2011", "2007"};
        zzgcm.zzb(r6, 6);
        return zzj(r6, 6);
    }

    public static zzgbc zzs(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11) {
        Object[] r1 = {r3, r4, r5, r6, r7, r8, r9, r10, r11};
        zzgcm.zzb(r1, 9);
        return zzj(r1, 9);
    }

    public static zzgbc zzt(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12) {
        Object[] r1 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12};
        zzgcm.zzb(r1, 10);
        return zzj(r1, 10);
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

    @Override // com.google.android.gms.internal.ads.zzgax, java.util.AbstractCollection, java.util.Collection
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
        if (zzfya.zza(get(r3), r8.get(r3)) == false) goto L7;
        r3 = r3 + 1;
        goto L14
    L39:
        return true;
    L19:
        Iterator<E> r4 = iterator();
        Iterator<E> r9 = r8.iterator();
    L21:
        if (r4.hasNext() == false) goto L29;
        if (r9.hasNext() == false) goto L7;
        if (zzfya.zza(r4.next(), r9.next()) == true) goto L21;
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

    @Override // com.google.android.gms.internal.ads.zzgax, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzu(0);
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
        return zzu(0);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r1) {
        return zzu(r1);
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

    @Override // com.google.android.gms.internal.ads.zzgax
    int zza(Object[] r5, int r6) {
        int r0 = size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        r5[r6 + r1] = get(r1);
        r1 = r1 + 1;
        goto L3
    L6:
        return r6 + r0;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    @Deprecated
    public final zzgbc zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    public final zzgdi zze() {
        return zzu(0);
    }

    public zzgbc zzh(int r2, int r3) {
        zzfyg.zzi(r2, r3, size());
        int r4 = r3 - r2;
        if (r4 != size()) goto L5;
        return this;
    L5:
        if (r4 != 0) goto L9;
        return zzgco.zza;
    L9:
        return new zzgbb(this, r2, r4);
    }

    public final zzgdj zzu(int r3) {
        zzfyg.zzb(r3, size(), "index");
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzgba(this, r3);
    }
}
