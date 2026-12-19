package com.google.android.libraries.places.internal;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzagw extends zzaes implements RandomAccess, zzagg, zzaho {
    private static final zzagw zza = null;
    private long[] zzb;
    private int zzc;

    static {
        zza = new zzagw(new long[0], 0, false);
    }

    zzagw() {
        this(new long[10], 0, true);
    }

    private zzagw(long[] r1, int r2, boolean r3) {
        super(r3);
        this.zzb = r1;
        this.zzc = r2;
    }

    public static zzagw zze() {
        return zza;
    }

    private final String zzg(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzh(int r2) {
        if (r2 < 0) goto L7;
        if (r2 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzg(r2));
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        long r0 = ((Long) r7).longValue();
        zza();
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
        throw new IndexOutOfBoundsException(zzg(r6));
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r7) {
        long r0 = ((Long) r7).longValue();
        zza();
        int r8 = this.zzc;
        long[] r2 = this.zzb;
        if (r8 != r2.length) goto L5;
        long[] r3 = new long[((r8 * 3) / 2) + 1];
        System.arraycopy(r2, 0, r3, 0, r8);
        this.zzb = r3;
    L5:
        long[] r9 = this.zzb;
        int r4 = this.zzc;
        this.zzc = r4 + 1;
        r9[r4] = r0;
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r0 = zzagi.zzd;
        r6.getClass();
        if ((r6 instanceof zzagw) == false) goto L5;
        zzagw r7 = (zzagw) r6;
        int r1 = r7.zzc;
        if (r1 != 0) goto L9;
        return false;
    L9:
        int r2 = this.zzc;
        if ((Integer.MAX_VALUE - r2) < r1) goto L17;
        int r3 = r2 + r1;
        long[] r4 = this.zzb;
        if (r3 <= r4.length) goto L14;
        this.zzb = Arrays.copyOf(r4, r3);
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

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzagw) == false) goto L8;
        zzagw r10 = (zzagw) r9;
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
        zzh(r4);
        return Long.valueOf(this.zzb[r4]);
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.zzc) goto L6;
        long r3 = this.zzb[r1];
        byte[] r2 = zzagi.zzd;
        r0 = (r0 * 31) + ((int) (r3 ^ (r3 >>> 32)));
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

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zza();
        zzh(r6);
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
        zza();
        if (r4 < r3) goto L7;
        long[] r0 = this.zzb;
        System.arraycopy(r0, r4, r0, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r5, Object r6) {
        long r0 = ((Long) r6).longValue();
        zza();
        zzh(r5);
        long[] r7 = this.zzb;
        long r2 = r7[r5];
        r7[r5] = r0;
        return Long.valueOf(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    public final long zzd(int r4) {
        zzh(r4);
        return this.zzb[r4];
    }

    @Override // com.google.android.libraries.places.internal.zzagh
    public final /* bridge */ /* synthetic */ zzagh zzf(int r4) {
        if (r4 < this.zzc) goto L7;
        return new zzagw(Arrays.copyOf(this.zzb, r4), this.zzc, true);
    L7:
        throw new IllegalArgumentException();
    }
}
