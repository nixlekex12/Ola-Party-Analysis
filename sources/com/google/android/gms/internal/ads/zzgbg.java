package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgbg extends zzgav {

    @CheckForNull
    Object[] zzd;
    private int zze;

    public zzgbg() {
        super(4);
    }

    zzgbg(int r1) {
        super(r1);
        this.zzd = new Object[zzgbh.zzh(r1)];
    }

    @Override // com.google.android.gms.internal.ads.zzgav, com.google.android.gms.internal.ads.zzgaw
    public final /* bridge */ /* synthetic */ zzgaw zzb(Object r1) {
        zzf(r1);
        return this;
    }

    public final zzgbg zzf(Object r6) {
        r6.getClass();
        if (this.zzd == null) goto L14;
        int r0 = zzgbh.zzh(this.zzb);
        Object[] r1 = this.zzd;
        if (r0 > r1.length) goto L14;
        int r2 = r1.length - 1;
        int r3 = r6.hashCode();
        int r4 = zzgau.zza(r3);
    L7:
        int r5 = r4 & r2;
        Object[] r7 = this.zzd;
        Object r8 = r7[r5];
        if (r8 == null) goto L9;
        if (r8.equals(r6) == true) goto L13;
        r4 = r5 + 1;
    L13:
        return this;
    L9:
        r7[r5] = r6;
        this.zze += r3;
        super.zza(r6);
    L14:
        this.zzd = null;
        super.zza(r6);
        return this;
    }

    public final zzgbg zzg(Object... r4) {
        if (this.zzd == null) goto L7;
        int r0 = 0;
    L5:
        if (r0 >= 2) goto L8;
        zzf(r4[r0]);
        r0 = r0 + 1;
    L8:
        return this;
    L7:
        zzd(r4, 2);
        goto L8
    }

    public final zzgbg zzh(Iterable r2) {
        r2.getClass();
        if (this.zzd == null) goto L8;
        Iterator r3 = r2.iterator();
    L6:
        if (r3.hasNext() == false) goto L9;
        zzf(r3.next());
    L9:
        return this;
    L8:
        super.zzc(r2);
        goto L9
    }

    public final zzgbh zzi() {
        int r0 = this.zzb;
        if (r0 == 0) goto L20;
        if (r0 != 1) goto L7;
        Object r1 = this.zza[0];
        Objects.requireNonNull(r1);
        return new zzgdf(r1);
    L7:
        if (this.zzd != null) goto L9;
    L14:
        zzgbh r2 = zzgbh.zzk(this.zzb, this.zza);
        this.zzb = r2.size();
    L15:
        this.zzc = true;
        this.zzd = null;
        return r2;
    L9:
        if (zzgbh.zzh(r0) != this.zzd.length) goto L14;
        int r3 = this.zzb;
        Object[] r4 = this.zza;
        if (zzgbh.zzt(r3, r4.length) == false) goto L13;
        r4 = Arrays.copyOf(r4, r3);
    L13:
        int r5 = this.zze;
        Object[] r6 = this.zzd;
        r2 = new zzgcu(r4, r5, r6, r6.length - 1, this.zzb);
        goto L15
    L20:
        return zzgcu.zza;
    }
}
