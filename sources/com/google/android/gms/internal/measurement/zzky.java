package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzky extends zzim implements RandomAccess, zzki, zzlq {
    private static final zzky zza = null;
    private long[] zzb;
    private int zzc;

    static {
        zzky r0 = new zzky(new long[0], 0);
        zza = r0;
        r0.zzb();
    }

    zzky() {
        this(new long[10], 0);
    }

    private zzky(long[] r1, int r2) {
        this.zzb = r1;
        this.zzc = r2;
    }

    public static zzky zzf() {
        return zza;
    }

    private final String zzh(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzi(int r2) {
        if (r2 < 0) goto L7;
        if (r2 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzh(r2));
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        long r0 = ((Long) r7).longValue();
        zzbS();
        if (r6 < 0) goto L13;
        int r8 = this.zzc;
        if (r6 > r8) goto L13;
        long[] r2 = this.zzb;
        if (r8 >= r2.length) goto L9;
        System.arraycopy(r2, r6, r2, r6 + 1, r8 - r6);
    L10:
        this.zzb[r6] = r0;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r9 = new long[((r8 * 3) / 2) + 1];
        System.arraycopy(r2, 0, r9, 0, r6);
        System.arraycopy(this.zzb, r6, r9, r6 + 1, this.zzc - r6);
        this.zzb = r9;
    L13:
        throw new IndexOutOfBoundsException(zzh(r6));
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        zzg(((Long) r3).longValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zzbS();
        zzkk.zze(r6);
        if ((r6 instanceof zzky) == false) goto L5;
        zzky r7 = (zzky) r6;
        int r0 = r7.zzc;
        if (r0 != 0) goto L9;
        return false;
    L9:
        int r2 = this.zzc;
        if ((Integer.MAX_VALUE - r2) < r0) goto L17;
        int r3 = r2 + r0;
        long[] r1 = this.zzb;
        if (r3 <= r1.length) goto L14;
        this.zzb = Arrays.copyOf(r1, r3);
    L14:
        System.arraycopy(r7.zzb, 0, this.zzb, this.zzc, r7.zzc);
        this.zzc = r3;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r2) {
        if (indexOf(r2) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzky) == false) goto L8;
        zzky r10 = (zzky) r9;
        if (this.zzc == r10.zzc) goto L12;
        return false;
    L12:
        long[] r11 = r10.zzb;
        int r1 = 0;
    L14:
        if (r1 >= this.zzc) goto L19;
        if (this.zzb[r1] != r11[r1]) goto L17;
        r1 = r1 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int r4) {
        zzi(r4);
        return Long.valueOf(this.zzb[r4]);
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.zzc) goto L6;
        r0 = (r0 * 31) + zzkk.zzc(this.zzb[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r8) {
        if ((r8 instanceof Long) == true) goto L5;
        return -1;
    L5:
        long r2 = ((Long) r8).longValue();
        int r9 = this.zzc;
        int r0 = 0;
    L6:
        if (r0 >= r9) goto L11;
        if (this.zzb[r0] == r2) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return r0;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zzbS();
        zzi(r6);
        long[] r0 = this.zzb;
        long r1 = r0[r6];
        int r3 = this.zzc;
        if (r6 >= (r3 - 1)) goto L5;
        System.arraycopy(r0, r6 + 1, r0, r6, (r3 - r6) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(r1);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zzbS();
        if (r4 < r3) goto L7;
        long[] r0 = this.zzb;
        System.arraycopy(r0, r4, r0, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r5, Object r6) {
        long r0 = ((Long) r6).longValue();
        zzbS();
        zzi(r5);
        long[] r7 = this.zzb;
        long r2 = r7[r5];
        r7[r5] = r0;
        return Long.valueOf(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzki
    public final long zza(int r4) {
        zzi(r4);
        return this.zzb[r4];
    }

    @Override // com.google.android.gms.internal.measurement.zzkj
    public final /* bridge */ /* synthetic */ zzkj zzd(int r1) {
        return zze(r1);
    }

    @Override // com.google.android.gms.internal.measurement.zzki
    public final zzki zze(int r3) {
        if (r3 < this.zzc) goto L7;
        return new zzky(Arrays.copyOf(this.zzb, r3), this.zzc);
    L7:
        throw new IllegalArgumentException();
    }

    public final void zzg(long r5) {
        zzbS();
        int r0 = this.zzc;
        long[] r1 = this.zzb;
        if (r0 != r1.length) goto L5;
        long[] r2 = new long[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r0);
        this.zzb = r2;
    L5:
        long[] r3 = this.zzb;
        int r4 = this.zzc;
        this.zzc = r4 + 1;
        r3[r4] = r5;
    }
}
