package com.google.android.gms.internal.ads;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcu extends zzgbh {
    static final zzgcu zza = null;
    private static final Object[] zzd = null;
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zze;
    private final transient int zzf;
    private final transient int zzg;

    static {
        Object[] r4 = new Object[0];
        zzd = r4;
        zza = new zzgcu(r4, 0, r4, 0, 0);
    }

    zzgcu(Object[] r1, int r2, Object[] r3, int r4, int r5) {
        this.zzb = r1;
        this.zze = r2;
        this.zzc = r3;
        this.zzf = r4;
        this.zzg = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzgax, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object r5) {
        if (r5 == null) goto L16;
        Object[] r1 = this.zzc;
        if (r1.length == 0) goto L16;
        int r2 = zzgau.zzb(r5);
    L8:
        int r3 = r2 & this.zzf;
        Object r4 = r1[r3];
        if (r4 == null) goto L10;
        if (r4.equals(r5) == true) goto L13;
        r2 = r3 + 1;
        goto L8
    L13:
        return true;
    L10:
        return false;
    L16:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgbh, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgbh, com.google.android.gms.internal.ads.zzgax, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzd().zzu(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final int zza(Object[] r4, int r5) {
        System.arraycopy(this.zzb, 0, r4, r5, this.zzg);
        return r5 + this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgbh, com.google.android.gms.internal.ads.zzgax
    public final zzgdi zze() {
        return zzd().zzu(0);
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final Object[] zzg() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    final zzgbc zzi() {
        return zzgbc.zzj(this.zzb, this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgbh
    final boolean zzu() {
        return true;
    }
}
