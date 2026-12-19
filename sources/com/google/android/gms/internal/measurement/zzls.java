package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzls extends zzim implements RandomAccess {
    private static final zzls zza = null;
    private Object[] zzb;
    private int zzc;

    static {
        zzls r0 = new zzls(new Object[0], 0);
        zza = r0;
        r0.zzb();
    }

    zzls() {
        this(new Object[10], 0);
    }

    private zzls(Object[] r1, int r2) {
        this.zzb = r1;
        this.zzc = r2;
    }

    public static zzls zze() {
        return zza;
    }

    private final String zzf(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzg(int r2) {
        if (r2 < 0) goto L7;
        if (r2 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzf(r2));
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final void add(int r5, Object r6) {
        zzbS();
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
        throw new IndexOutOfBoundsException(zzf(r5));
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r5) {
        zzbS();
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

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final Object remove(int r5) {
        zzbS();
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

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final Object set(int r3, Object r4) {
        zzbS();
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

    @Override // com.google.android.gms.internal.measurement.zzkj
    public final /* bridge */ /* synthetic */ zzkj zzd(int r3) {
        if (r3 < this.zzc) goto L7;
        return new zzls(Arrays.copyOf(this.zzb, r3), this.zzc);
    L7:
        throw new IllegalArgumentException();
    }
}
