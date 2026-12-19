package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzbk extends zzal implements RandomAccess, zzdm {
    private static final zzbk zza = null;
    private double[] zzb;
    private int zzc;

    static {
        zza = new zzbk(new double[0], 0, false);
    }

    zzbk() {
        this(new double[10], 0, true);
    }

    private zzbk(double[] r1, int r2, boolean r3) {
        super(r3);
        this.zzb = r1;
        this.zzc = r2;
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

    @Override // com.google.android.gms.internal.play_billing.zzal, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r6, Object r7) {
        double r0 = ((Double) r7).doubleValue();
        zza();
        if (r6 < 0) goto L13;
        int r8 = this.zzc;
        if (r6 > r8) goto L13;
        double[] r2 = this.zzb;
        if (r8 >= r2.length) goto L9;
        System.arraycopy(r2, r6, r2, r6 + 1, r8 - r6);
    L10:
        this.zzb[r6] = r0;
        this.zzc++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        double[] r9 = new double[((r8 * 3) / 2) + 1];
        System.arraycopy(r2, 0, r9, 0, r6);
        System.arraycopy(this.zzb, r6, r9, r6 + 1, this.zzc - r6);
        this.zzb = r9;
    L13:
        throw new IndexOutOfBoundsException(zzf(r6));
    }

    @Override // com.google.android.gms.internal.play_billing.zzal, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        zze(((Double) r3).doubleValue());
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzal, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r0 = zzcg.zzd;
        r6.getClass();
        if ((r6 instanceof zzbk) == false) goto L5;
        zzbk r7 = (zzbk) r6;
        int r1 = r7.zzc;
        if (r1 != 0) goto L9;
        return false;
    L9:
        int r2 = this.zzc;
        if ((Integer.MAX_VALUE - r2) < r1) goto L17;
        int r3 = r2 + r1;
        double[] r4 = this.zzb;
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

    @Override // com.google.android.gms.internal.play_billing.zzal, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof zzbk) == false) goto L8;
        zzbk r10 = (zzbk) r9;
        if (this.zzc == r10.zzc) goto L12;
        return false;
    L12:
        double[] r11 = r10.zzb;
        int r1 = 0;
    L14:
        if (r1 >= this.zzc) goto L19;
        if (Double.doubleToLongBits(this.zzb[r1]) != Double.doubleToLongBits(r11[r1])) goto L17;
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
        zzg(r4);
        return Double.valueOf(this.zzb[r4]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzal, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.zzc) goto L6;
        long r2 = Double.doubleToLongBits(this.zzb[r1]);
        byte[] r4 = zzcg.zzd;
        r0 = (r0 * 31) + ((int) (r2 ^ (r2 >>> 32)));
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r8) {
        if ((r8 instanceof Double) == true) goto L5;
        return -1;
    L5:
        double r2 = ((Double) r8).doubleValue();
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

    @Override // com.google.android.gms.internal.play_billing.zzal, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r6) {
        zza();
        zzg(r6);
        double[] r0 = this.zzb;
        double r1 = r0[r6];
        int r3 = this.zzc;
        if (r6 >= (r3 - 1)) goto L5;
        System.arraycopy(r0, r6 + 1, r0, r6, (r3 - r6) - 1);
    L5:
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(r1);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        double[] r0 = this.zzb;
        System.arraycopy(r0, r4, r0, r3, this.zzc - r4);
        this.zzc -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.play_billing.zzal, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r5, Object r6) {
        double r0 = ((Double) r6).doubleValue();
        zza();
        zzg(r5);
        double[] r7 = this.zzb;
        double r2 = r7[r5];
        r7[r5] = r0;
        return Double.valueOf(r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcf
    public final /* bridge */ /* synthetic */ zzcf zzd(int r4) {
        if (r4 < this.zzc) goto L7;
        return new zzbk(Arrays.copyOf(this.zzb, r4), this.zzc, true);
    L7:
        throw new IllegalArgumentException();
    }

    public final void zze(double r5) {
        zza();
        int r0 = this.zzc;
        double[] r1 = this.zzb;
        if (r0 != r1.length) goto L5;
        double[] r2 = new double[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r0);
        this.zzb = r2;
    L5:
        double[] r3 = this.zzb;
        int r4 = this.zzc;
        this.zzc = r4 + 1;
        r3[r4] = r5;
    }
}
