package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgbh<E> extends zzgax<E> implements Set<E> {

    @CheckForNull
    private transient zzgbc zza;

    zzgbh() {
    }

    static int zzh(int r6) {
        int r7 = Math.max(r6, 2);
        if (r7 >= 751619276) goto L10;
        int r0 = Integer.highestOneBit(r7 - 1);
    L5:
        r0 = r0 + r0;
        if ((((double) r0) * 0.7d) < r7) goto L5;
        return r0;
    L10:
        if (r7 >= 1073741824) goto L12;
        boolean r8 = true;
    L13:
        zzfyg.zzf(r8, "collection too large");
        return 1073741824;
    L12:
        r8 = false;
        goto L13
    }

    public static zzgbg zzj(int r1) {
        return new zzgbg(r1);
    }

    static /* bridge */ /* synthetic */ zzgbh zzk(int r0, Object[] r1) {
        return zzv(r0, r1);
    }

    public static zzgbh zzl(Collection r2) {
        if ((r2 instanceof zzgbh) == true) goto L5;
    L9:
        Object[] r3 = r2.toArray();
        return zzv(r3.length, r3);
    L5:
        if ((r2 instanceof SortedSet) == true) goto L9;
        zzgbh r0 = (zzgbh) r2;
        if (r0.zzf() == true) goto L9;
        return r0;
    }

    public static zzgbh zzm(Object[] r2) {
        int r0 = r2.length;
        if (r0 == 0) goto L11;
        if (r0 == 1) goto L9;
        return zzv(r0, (Object[]) r2.clone());
    L9:
        return new zzgdf(r2[0]);
    L11:
        return zzgcu.zza;
    }

    public static zzgbh zzn() {
        return zzgcu.zza;
    }

    public static zzgbh zzo(Object r1) {
        return new zzgdf(r1);
    }

    public static zzgbh zzp(Object r3, Object r4) {
        return zzv(2, new Object[]{r3, r4});
    }

    public static zzgbh zzq(Object r3, Object r4, Object r5) {
        return zzv(3, new Object[]{r3, r4, r5});
    }

    public static zzgbh zzr(Object r3, Object r4, Object r5, Object r6, Object r7) {
        return zzv(5, new Object[]{r3, r4, r5, r6, r7});
    }

    @SafeVarargs
    public static zzgbh zzs(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object... r9) {
        Object[] r1 = new Object[12];
        r1[0] = r3;
        r1[1] = r4;
        r1[2] = r5;
        r1[3] = r6;
        r1[4] = r7;
        r1[5] = r8;
        System.arraycopy(r9, 0, r1, 6, 6);
        return zzv(12, r1);
    }

    static /* bridge */ /* synthetic */ boolean zzt(int r0, int r1) {
        return zzw(r0, r1);
    }

    private static zzgbh zzv(int r13, Object... r14) {
        if (r13 == 0) goto L31;
        if (r13 == 1) goto L28;
        int r2 = zzh(r13);
        Object[] r6 = new Object[r2];
        int r7 = r2 - 1;
        int r3 = 0;
        int r5 = 0;
        int r8 = 0;
    L6:
        if (r3 >= r13) goto L15;
        Object r4 = r14[r3];
        zzgcm.zza(r4, r3);
        int r9 = r4.hashCode();
        int r10 = zzgau.zza(r9);
    L8:
        int r11 = r10 & r7;
        Object r12 = r6[r11];
        if (r12 == null) goto L10;
        if (r12.equals(r4) == true) goto L14;
        r10 = r10 + 1;
    L14:
        r3 = r3 + 1;
        goto L6
    L10:
        r14[r8] = r4;
        r6[r11] = r4;
        r5 = r5 + r9;
        r8 = r8 + 1;
        goto L14
    L15:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L20;
        Object r15 = r14[0];
        Objects.requireNonNull(r15);
        return new zzgdf(r15);
    L20:
        if (zzh(r8) >= (r2 / 2)) goto L24;
        return zzv(r8, r14);
    L24:
        if (zzw(r8, r14.length) == false) goto L27;
        r14 = Arrays.copyOf(r14, r8);
    L27:
        return new zzgcu(r14, r5, r6, r7, r8);
    L28:
        Object r16 = r14[0];
        Objects.requireNonNull(r16);
        return new zzgdf(r16);
    L31:
        return zzgcu.zza;
    }

    private static boolean zzw(int r1, int r2) {
        if (r1 >= ((r2 >> 1) + (r2 >> 2))) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzgbh) == false) goto L16;
        if (zzu() == false) goto L16;
        if (((zzgbh) r3).zzu() == false) goto L16;
        if (hashCode() == r3.hashCode()) goto L16;
        return false;
    L16:
        return zzgde.zzd(this, r3);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzgde.zza(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgax, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zze();
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    public zzgbc zzd() {
        zzgbc r0 = this.zza;
        if (r0 != null) goto L6;
        zzgbc r1 = zzi();
        this.zza = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    public abstract zzgdi zze();

    zzgbc zzi() {
        Object[] r0 = toArray();
        int r1 = zzgbc.zzd;
        return zzgbc.zzj(r0, r0.length);
    }

    boolean zzu() {
        return false;
    }
}
