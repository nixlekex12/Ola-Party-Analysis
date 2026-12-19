package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public class zzagn {
    private static final zzafo zzb = null;
    protected volatile zzahh zza;
    private volatile zzafe zzc;

    static {
        zzb = zzafo.zza;
    }

    public zzagn() {
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzagn) == true) goto L9;
        return false;
    L9:
        zzagn r4 = (zzagn) r3;
        zzahh r0 = this.zza;
        zzahh r1 = r4.zza;
        if (r0 != null) goto L15;
        if (r1 != null) goto L15;
        return zzb().equals(r4.zzb());
    L15:
        if (r0 == null) goto L20;
        if (r1 == null) goto L20;
        return r0.equals(r1);
    L20:
        if (r0 == null) goto L23;
        r4.zzc(r0.zzt());
        return r0.equals(r4.zza);
    L23:
        zzc(r1.zzt());
        return this.zza.equals(r1);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc == null) goto L7;
        return ((zzafb) this.zzc).zza.length;
    L7:
        if (this.zza != null) goto L9;
        return 0;
    L9:
        return this.zza.zzv();
    }

    public final zzafe zzb() {
        if (this.zzc != null) goto L5;
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L8:
        if (this.zzc == null) goto L13;
        zzafe r0 = this.zzc;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return r0;
    L13:
        if (this.zza != null) goto L16;
        zzafe r1 = zzafe.zzb;     // Catch: Throwable -> L20
    L15:
        this.zzc = r1;     // Catch: Throwable -> L20
        zzafe r2 = this.zzc;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return r2;
    L16:
        r1 = this.zza.zzs();     // Catch: Throwable -> L20
        goto L15
    L5:
        return this.zzc;
    }

    protected final void zzc(zzahh r2) {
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
        this.zza = r2;     // Catch: zzagk -> L10 Throwable -> L15
        this.zzc = zzafe.zzb;     // Catch: zzagk -> L10 Throwable -> L15
    L11:
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L10:
        this.zza = r2;     // Catch: Throwable -> L15
        this.zzc = zzafe.zzb;     // Catch: Throwable -> L15
        goto L11
    }
}
