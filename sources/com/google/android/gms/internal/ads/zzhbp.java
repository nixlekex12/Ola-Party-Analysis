package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzhbp extends zzgzl implements RandomAccess, zzhbw, zzhdn {
    private static final zzhbp zza = null;
    private int[] zzb;
    private int zzc;

    static {
        zza = new zzhbp(new int[0], 0, false);
    }

    zzhbp() {
        this(new int[10], 0, true);
    }

    private zzhbp(int[] r1, int r2, boolean r3) {
        super(r3);
        this.zzb = r1;
        this.zzc = r2;
    }

    public static zzhbp zzg() {
        return zza;
    }

    private final String zzj(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzk(int r2) {
        if (r2 < 0) goto L7;
        if (r2 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzj(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r5, Object r6) {
        int r7 = ((Integer) r6).intValue();
        zzdJ();
        if (r5 < 0) goto L13;
        int r0 = this.zzc;
        if (r5 > r0) goto L13;
        int r1 = r5 + 1;
        int[] r2 = this.zzb;
        if (r0 >= r2.length) goto L9;
        System.arraycopy(r2, r5, r2, r1, r0 - r5);
    L10:
        this.zzb[r5] = r7;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        int[] r3 = new int[((r0 * 3) / 2) + 1];
        System.arraycopy(r2, 0, r3, 0, r5);
        System.arraycopy(this.zzb, r5, r3, r1, this.zzc - r5);
        this.zzb = r3;
    L13:
        throw new IndexOutOfBoundsException(zzj(r5));
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r1) {
        zzi(((Integer) r1).intValue());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zzdJ();
        byte[] r0 = zzhcb.zzd;
        r6.getClass();
        if ((r6 instanceof zzhbp) == false) goto L5;
        zzhbp r7 = (zzhbp) r6;
        int r1 = r7.zzc;
        if (r1 != 0) goto L9;
        return false;
    L9:
        int r2 = this.zzc;
        if ((Integer.MAX_VALUE - r2) < r1) goto L17;
        int r3 = r2 + r1;
        int[] r4 = this.zzb;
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

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzhbp) == false) goto L8;
        zzhbp r7 = (zzhbp) r6;
        if (this.zzc == r7.zzc) goto L12;
        return false;
    L12:
        int[] r8 = r7.zzb;
        int r1 = 0;
    L14:
        if (r1 >= this.zzc) goto L19;
        if (this.zzb[r1] != r8[r1]) goto L17;
        r1 = r1 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int r2) {
        zzk(r2);
        return Integer.valueOf(this.zzb[r2]);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.zzc) goto L6;
        r0 = (r0 * 31) + this.zzb[r1];
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r5) {
        if ((r5 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        int r6 = ((Integer) r5).intValue();
        int r0 = this.zzc;
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        if (this.zzb[r2] == r6) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return r2;
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r5) {
        zzdJ();
        zzk(r5);
        int[] r0 = this.zzb;
        int r1 = r0[r5];
        int r2 = this.zzc;
        if (r5 >= (r2 - 1)) goto L5;
        System.arraycopy(r0, r5 + 1, r0, r5, (r2 - r5) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(r1);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zzdJ();
        if (r4 < r3) goto L7;
        int[] r0 = this.zzb;
        System.arraycopy(r0, r4, r0, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
        return Integer.valueOf(zze(r1, ((Integer) r2).intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final int zzd(int r2) {
        zzk(r2);
        return this.zzb[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final int zze(int r3, int r4) {
        zzdJ();
        zzk(r3);
        int[] r0 = this.zzb;
        int r1 = r0[r3];
        r0[r3] = r4;
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final /* bridge */ /* synthetic */ zzhca zzf(int r1) {
        return zzh(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final zzhbw zzh(int r4) {
        if (r4 < this.zzc) goto L7;
        return new zzhbp(Arrays.copyOf(this.zzb, r4), this.zzc, true);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    public final void zzi(int r5) {
        zzdJ();
        int r0 = this.zzc;
        int[] r1 = this.zzb;
        if (r0 != r1.length) goto L5;
        int[] r2 = new int[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r0);
        this.zzb = r2;
    L5:
        int[] r3 = this.zzb;
        int r4 = this.zzc;
        this.zzc = r4 + 1;
        r3[r4] = r5;
    }
}
