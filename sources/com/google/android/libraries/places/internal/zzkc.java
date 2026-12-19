package com.google.android.libraries.places.internal;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkc extends zzkd {
    public static final /* synthetic */ int zzc = 0;
    private static final zzkc zzd = null;
    final zzjl zza;
    final zzjl zzb;

    static {
        zzd = new zzkc(zzjj.zzb(), zzjh.zzb());
    }

    private zzkc(zzjl r2, zzjl r3) {
        this.zza = r2;
        this.zzb = r3;
        if (r2.zza(r3) > 0) goto L10;
        if (r2 == zzjh.zzb()) goto L10;
        if (r3 == zzjj.zzb()) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Invalid range: ".concat(zze(r2, r3)));
    }

    public static zzkc zza(Comparable r2) {
        return new zzkc(new zzjk(r2), zzjh.zzb());
    }

    public static zzkc zzb(Comparable r1, Comparable r2) {
        return new zzkc(new zzjk(r1), new zzji(r2));
    }

    public static zzkc zzc(Comparable r1, Comparable r2) {
        return new zzkc(new zzjk(r1), new zzjk(r2));
    }

    private static String zze(zzjl r2, zzjl r3) {
        StringBuilder r0 = new StringBuilder(16);
        r2.zzc(r0);
        r0.append("..");
        r3.zzd(r0);
        return r0.toString();
    }

    public final boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof zzkc) == false) goto L10;
        zzkc r5 = (zzkc) r4;
        if (this.zza.equals(r5.zza) == false) goto L10;
        if (this.zzb.equals(r5.zzb) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        return zze(this.zza, this.zzb);
    }

    public final boolean zzd(Comparable r2) {
        r2.getClass();
        if (this.zza.zze(r2) == true) goto L5;
        return false;
    L5:
        if (this.zzb.zze(r2) == true) goto L10;
        return true;
    L10:
        return false;
    }
}
