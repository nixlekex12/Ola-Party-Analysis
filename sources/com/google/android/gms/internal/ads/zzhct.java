package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzhct extends zzgzl implements RandomAccess, zzhbz, zzhdn {
    private static final zzhct zza = null;
    private long[] zzb;
    private int zzc;

    static {
        zza = new zzhct(new long[0], 0, false);
    }

    zzhct() {
        this(new long[10], 0, true);
    }

    private zzhct(long[] r1, int r2, boolean r3) {
        super(r3);
        this.zzb = r1;
        this.zzc = r2;
    }

    public static zzhct zzh() {
        return zza;
    }

    private final String zzi(int r4) {
        return "Index:" + r4 + ", Size:" + this.zzc;
    }

    private final void zzj(int r2) {
        if (r2 < 0) goto L7;
        if (r2 >= this.zzc) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(zzi(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        long r0 = ((Long) r7).longValue();
        zzdJ();
        if (r6 < 0) goto L13;
        int r8 = this.zzc;
        if (r6 > r8) goto L13;
        int r2 = r6 + 1;
        long[] r3 = this.zzb;
        if (r8 >= r3.length) goto L9;
        System.arraycopy(r3, r6, r3, r2, r8 - r6);
    L10:
        this.zzb[r6] = r0;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r9 = new long[((r8 * 3) / 2) + 1];
        System.arraycopy(r3, 0, r9, 0, r6);
        System.arraycopy(this.zzb, r6, r9, r2, this.zzc - r6);
        this.zzb = r9;
    L13:
        throw new IndexOutOfBoundsException(zzi(r6));
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        zzg(((Long) r3).longValue());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zzdJ();
        byte[] r0 = zzhcb.zzd;
        r6.getClass();
        if ((r6 instanceof zzhct) == false) goto L5;
        zzhct r7 = (zzhct) r6;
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

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzhct) == false) goto L8;
        zzhct r10 = (zzhct) r9;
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
        zzj(r4);
        return Long.valueOf(this.zzb[r4]);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.zzc) goto L6;
        long r3 = this.zzb[r1];
        byte[] r2 = zzhcb.zzd;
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

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zzdJ();
        zzj(r6);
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
        zzdJ();
        if (r4 < r3) goto L7;
        long[] r0 = this.zzb;
        System.arraycopy(r0, r4, r0, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return Long.valueOf(zzd(r3, ((Long) r4).longValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhbz
    public final long zza(int r4) {
        zzj(r4);
        return this.zzb[r4];
    }

    @Override // com.google.android.gms.internal.ads.zzhbz
    public final long zzd(int r4, long r5) {
        zzdJ();
        zzj(r4);
        long[] r0 = this.zzb;
        long r1 = r0[r4];
        r0[r4] = r5;
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhbz
    public final zzhbz zze(int r4) {
        if (r4 < this.zzc) goto L7;
        return new zzhct(Arrays.copyOf(this.zzb, r4), this.zzc, true);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final /* bridge */ /* synthetic */ zzhca zzf(int r1) {
        return zze(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhbz
    public final void zzg(long r5) {
        zzdJ();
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
