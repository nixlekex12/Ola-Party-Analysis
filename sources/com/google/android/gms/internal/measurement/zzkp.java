package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public class zzkp {
    private static final zzjo zzb = null;
    protected volatile zzlj zza;
    private volatile zzjb zzc;

    static {
        zzb = zzjo.zza();
    }

    public zzkp() {
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzkp) == true) goto L9;
        return false;
    L9:
        zzkp r4 = (zzkp) r3;
        zzlj r0 = this.zza;
        zzlj r1 = r4.zza;
        if (r0 != null) goto L15;
        if (r1 != null) goto L15;
        return zzb().equals(r4.zzb());
    L15:
        if (r0 == null) goto L20;
        if (r1 == null) goto L20;
        return r0.equals(r1);
    L20:
        if (r0 == null) goto L23;
        r4.zzc(r0.zzbR());
        return r0.equals(r4.zza);
    L23:
        zzc(r1.zzbR());
        return this.zza.equals(r1);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc == null) goto L7;
        return ((zziy) this.zzc).zza.length;
    L7:
        if (this.zza != null) goto L9;
        return 0;
    L9:
        return this.zza.zzbz();
    }

    public final zzjb zzb() {
        if (this.zzc != null) goto L5;
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L8:
        if (this.zzc == null) goto L13;
        zzjb r0 = this.zzc;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return r0;
    L13:
        if (this.zza != null) goto L16;
        zzjb r1 = zzjb.zzb;     // Catch: Throwable -> L20
    L15:
        this.zzc = r1;     // Catch: Throwable -> L20
        zzjb r2 = this.zzc;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return r2;
    L16:
        r1 = this.zza.zzbv();     // Catch: Throwable -> L20
        goto L15
    L5:
        return this.zzc;
    }

    protected final void zzc(zzlj r2) {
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
        this.zza = r2;     // Catch: zzkm -> L10 Throwable -> L15
        this.zzc = zzjb.zzb;     // Catch: zzkm -> L10 Throwable -> L15
    L11:
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L10:
        this.zza = r2;     // Catch: Throwable -> L15
        this.zzc = zzjb.zzb;     // Catch: Throwable -> L15
        goto L11
    }
}
