package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvc {
    private final zzdvh zza;
    private final Executor zzb;
    private final Map zzc;

    public zzdvc(zzdvh r1, Executor r2) {
        this.zza = r1;
        this.zzc = r1.zza();
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ zzdvh zzb(zzdvc r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Map zzc(zzdvc r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Executor zzd(zzdvc r0) {
        return r0.zzb;
    }

    public final zzdvb zza() {
        zzdvb r0 = new zzdvb(this);
        zzdvb.zza(r0);
        return r0;
    }

    public final void zze() {
        zzbeg r0 = zzbep.zzlG;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        zzdvb r1 = zza();
        r1.zzb("action", "pecr");
        r1.zzf();
    }
}
