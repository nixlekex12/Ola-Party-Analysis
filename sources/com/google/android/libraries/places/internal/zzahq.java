package com.google.android.libraries.places.internal;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzahq extends zzaes implements RandomAccess {
    private static final zzahq zza = null;
    private Object[] zzb;
    private int zzc;

    static {
        zza = new zzahq(new Object[0], 0, false);
    }

    zzahq() {
        this(new Object[10], 0, true);
    }

    private zzahq(Object[] r1, int r2, boolean r3) {
        super(r3);
        this.zzb = r1;
        this.zzc = r2;
    }

    public static zzahq zzd() {
        return zza;
    }

    private final String zze(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzg(int r2) {
        if (r2 < 0) goto L7;
        if (r2 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zze(r2));
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final void add(int r5, Object r6) {
        zza();
        if (r5 < 0) goto L13;
        int r0 = this.zzc;
        if (r5 > r0) goto L13;
        Object[] r1 = this.zzb;
        if (r0 >= r1.length) goto L9;
        System.arraycopy(r1, r5, r1, r5 + 1, r0 - r5);
    L10:
        this.zzb[r5] = r6;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r2 = new Object[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r5);
        System.arraycopy(this.zzb, r5, r2, r5 + 1, this.zzc - r5);
        this.zzb = r2;
    L13:
        throw new IndexOutOfBoundsException(zze(r5));
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r5) {
        zza();
        int r0 = this.zzc;
        Object[] r1 = this.zzb;
        if (r0 != r1.length) goto L5;
        this.zzb = Arrays.copyOf(r1, ((r0 * 3) / 2) + 1);
    L5:
        Object[] r2 = this.zzb;
        int r3 = this.zzc;
        this.zzc = r3 + 1;
        r2[r3] = r5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r2) {
        zzg(r2);
        return this.zzb[r2];
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final Object remove(int r5) {
        zza();
        zzg(r5);
        Object[] r0 = this.zzb;
        Object r1 = r0[r5];
        int r2 = this.zzc;
        if (r5 >= (r2 - 1)) goto L5;
        System.arraycopy(r0, r5 + 1, r0, r5, (r2 - r5) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return r1;
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final Object set(int r3, Object r4) {
        zza();
        zzg(r3);
        Object[] r0 = this.zzb;
        Object r1 = r0[r3];
        r0[r3] = r4;
        ((AbstractList) this).modCount++;
        return r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzagh
    public final /* bridge */ /* synthetic */ zzagh zzf(int r4) {
        if (r4 < this.zzc) goto L7;
        return new zzahq(Arrays.copyOf(this.zzb, r4), this.zzc, true);
    L7:
        throw new IllegalArgumentException();
    }
}
