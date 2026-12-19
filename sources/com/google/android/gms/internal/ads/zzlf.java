package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlf {
    public zzmg zza;
    public int zzb;
    public boolean zzc;
    public int zzd;
    public boolean zze;
    public int zzf;
    private boolean zzg;

    public zzlf(zzmg r1) {
        this.zza = r1;
    }

    static /* bridge */ /* synthetic */ boolean zze(zzlf r0) {
        return r0.zzg;
    }

    public final void zza(int r3) {
        boolean r1 = true;
        if (1 == ((this.zzg ? 1 : 0) | r3)) goto L5;
        r1 = false;
    L5:
        this.zzg = r1;
        this.zzb += r3;
    }

    public final void zzb(int r2) {
        this.zzg = true;
        this.zze = true;
        this.zzf = r2;
    }

    public final void zzc(zzmg r3) {
        boolean r0 = this.zzg;
        if (this.zza == r3) goto L5;
        boolean r1 = true;
    L6:
        this.zzg = r0 | r1;
        this.zza = r3;
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void zzd(int r4) {
        boolean r1 = true;
        if (this.zzc == true) goto L5;
    L11:
        this.zzg = true;
        this.zzc = true;
        this.zzd = r4;
        return;
    L5:
        if (this.zzd == 5) goto L11;
        if (r4 == 5) goto L9;
        r1 = false;
    L9:
        zzeq.zzd(r1);
    }
}
