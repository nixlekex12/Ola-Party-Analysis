package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzhbf extends zzgzl implements RandomAccess, zzhbv, zzhdn {
    private static final zzhbf zza = null;
    private float[] zzb;
    private int zzc;

    static {
        zza = new zzhbf(new float[0], 0, false);
    }

    zzhbf() {
        this(new float[10], 0, true);
    }

    private zzhbf(float[] r1, int r2, boolean r3) {
        super(r3);
        this.zzb = r1;
        this.zzc = r2;
    }

    public static zzhbf zze() {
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
    public final /* synthetic */ void add(int r5, Object r6) {
        float r7 = ((Float) r6).floatValue();
        zzdJ();
        if (r5 < 0) goto L13;
        int r0 = this.zzc;
        if (r5 > r0) goto L13;
        int r1 = r5 + 1;
        float[] r2 = this.zzb;
        if (r0 >= r2.length) goto L9;
        System.arraycopy(r2, r5, r2, r1, r0 - r5);
    L10:
        this.zzb[r5] = r7;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        float[] r3 = new float[((r0 * 3) / 2) + 1];
        System.arraycopy(r2, 0, r3, 0, r5);
        System.arraycopy(this.zzb, r5, r3, r1, this.zzc - r5);
        this.zzb = r3;
    L13:
        throw new IndexOutOfBoundsException(zzi(r5));
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r1) {
        zzh(((Float) r1).floatValue());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zzdJ();
        byte[] r0 = zzhcb.zzd;
        r6.getClass();
        if ((r6 instanceof zzhbf) == false) goto L5;
        zzhbf r7 = (zzhbf) r6;
        int r1 = r7.zzc;
        if (r1 != 0) goto L9;
        return false;
    L9:
        int r2 = this.zzc;
        if ((Integer.MAX_VALUE - r2) < r1) goto L17;
        int r3 = r2 + r1;
        float[] r4 = this.zzb;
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
        if ((r6 instanceof zzhbf) == false) goto L8;
        zzhbf r7 = (zzhbf) r6;
        if (this.zzc == r7.zzc) goto L12;
        return false;
    L12:
        float[] r8 = r7.zzb;
        int r1 = 0;
    L14:
        if (r1 >= this.zzc) goto L19;
        if (Float.floatToIntBits(this.zzb[r1]) != Float.floatToIntBits(r8[r1])) goto L17;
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
        zzj(r2);
        return Float.valueOf(this.zzb[r2]);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.zzc) goto L6;
        r0 = (r0 * 31) + Float.floatToIntBits(this.zzb[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r5) {
        if ((r5 instanceof Float) == true) goto L5;
        return -1;
    L5:
        float r6 = ((Float) r5).floatValue();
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
        zzj(r5);
        float[] r0 = this.zzb;
        float r1 = r0[r5];
        int r2 = this.zzc;
        if (r5 >= (r2 - 1)) goto L5;
        System.arraycopy(r0, r5 + 1, r0, r5, (r2 - r5) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(r1);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zzdJ();
        if (r4 < r3) goto L7;
        float[] r0 = this.zzb;
        System.arraycopy(r0, r4, r0, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        float r5 = ((Float) r4).floatValue();
        zzdJ();
        zzj(r3);
        float[] r0 = this.zzb;
        float r1 = r0[r3];
        r0[r3] = r5;
        return Float.valueOf(r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    public final float zzd(int r2) {
        zzj(r2);
        return this.zzb[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final /* bridge */ /* synthetic */ zzhca zzf(int r1) {
        return zzg(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhbv
    public final zzhbv zzg(int r4) {
        if (r4 < this.zzc) goto L7;
        return new zzhbf(Arrays.copyOf(this.zzb, r4), this.zzc, true);
    L7:
        throw new IllegalArgumentException();
    }

    public final void zzh(float r5) {
        zzdJ();
        int r0 = this.zzc;
        float[] r1 = this.zzb;
        if (r0 != r1.length) goto L5;
        float[] r2 = new float[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r0);
        this.zzb = r2;
    L5:
        float[] r3 = this.zzb;
        int r4 = this.zzc;
        this.zzc = r4 + 1;
        r3[r4] = r5;
    }
}
