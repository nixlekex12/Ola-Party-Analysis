package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlm {
    private long zza;
    private float zzb;
    private long zzc;

    public zzlm() {
        this.zza = -9223372036854775807L;
        this.zzb = -3.4028235E38f;
        this.zzc = -9223372036854775807L;
    }

    /* synthetic */ zzlm(zzlo r3, zzll r4) {
        this.zza = r3.zza;
        this.zzb = r3.zzb;
        this.zzc = r3.zzc;
    }

    static /* bridge */ /* synthetic */ float zza(zzlm r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ long zzb(zzlm r2) {
        return r2.zzc;
    }

    static /* bridge */ /* synthetic */ long zzc(zzlm r2) {
        return r2.zza;
    }

    public final zzlm zzd(long r7) {
        boolean r2 = true;
        if (r7 < 0) goto L5;
    L8:
        zzeq.zzd(r2);
        this.zzc = r7;
        return this;
    L5:
        if (r7 != (-9223372036854775807L)) goto L7;
        r7 = -9223372036854775807L;
        goto L8
    L7:
        r2 = false;
        goto L8
    }

    public final zzlm zze(long r1) {
        this.zza = r1;
        return this;
    }

    public final zzlm zzf(float r3) {
        boolean r0 = true;
        if (r3 <= 0.0f) goto L5;
    L8:
        zzeq.zzd(r0);
        this.zzb = r3;
        return this;
    L5:
        if (r3 == (-3.4028235E38f)) goto L8;
        r0 = false;
        goto L8
    }

    public final zzlo zzg() {
        return new zzlo(this, null);
    }
}
