package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public class zzhck {
    private static final zzhay zzb = null;
    protected volatile zzhde zza;
    private volatile zzhac zzc;

    static {
        zzb = zzhay.zza;
    }

    public zzhck() {
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzhck) == true) goto L9;
        return false;
    L9:
        zzhck r4 = (zzhck) r3;
        zzhde r0 = this.zza;
        zzhde r1 = r4.zza;
        if (r0 != null) goto L15;
        if (r1 != null) goto L15;
        return zzb().equals(r4.zzb());
    L15:
        if (r0 == null) goto L20;
        if (r1 == null) goto L20;
        return r0.equals(r1);
    L20:
        if (r0 == null) goto L23;
        r4.zzd(r0.zzbt());
        return r0.equals(r4.zza);
    L23:
        zzd(r1.zzbt());
        return this.zza.equals(r1);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc == null) goto L7;
        return ((zzgzy) this.zzc).zza.length;
    L7:
        if (this.zza != null) goto L9;
        return 0;
    L9:
        return this.zza.zzaY();
    }

    public final zzhac zzb() {
        if (this.zzc != null) goto L5;
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L8:
        if (this.zzc == null) goto L13;
        zzhac r0 = this.zzc;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return r0;
    L13:
        if (this.zza != null) goto L16;
        zzhac r1 = zzhac.zzb;     // Catch: Throwable -> L20
    L15:
        this.zzc = r1;     // Catch: Throwable -> L20
        zzhac r2 = this.zzc;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return r2;
    L16:
        r1 = this.zza.zzaN();     // Catch: Throwable -> L20
        goto L15
    L5:
        return this.zzc;
    }

    public final zzhde zzc(zzhde r3) {
        zzhde r0 = this.zza;
        this.zzc = null;
        this.zza = r3;
        return r0;
    }

    protected final void zzd(zzhde r2) {
        if (this.zza == null) goto L5;
        return;
    L5:
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (this.zza == null) goto L18;
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L18:
        this.zza = r2;     // Catch: zzhcd -> L12 Throwable -> L15
        this.zzc = zzhac.zzb;     // Catch: zzhcd -> L12 Throwable -> L15
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L12:
        this.zza = r2;     // Catch: Throwable -> L15
        this.zzc = zzhac.zzb;     // Catch: Throwable -> L15
        goto L13
    }
}
