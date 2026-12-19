package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class zzccu {
    private final zzccn zza;
    private final AtomicInteger zzb;

    public zzccu() {
        zzccn r0 = new zzccn();
        this.zza = r0;
        this.zzb = new AtomicInteger(0);
        zzgft.zzr(r0, new zzccs(this), zzcci.zzf);
    }

    static /* bridge */ /* synthetic */ AtomicInteger zzf(zzccu r0) {
        return r0.zzb;
    }

    @Deprecated
    public final int zze() {
        return this.zzb.get();
    }

    @Deprecated
    public final void zzg() {
        Exception r0 = new Exception();
        this.zza.zzd(r0);
    }

    @Deprecated
    public final void zzh(Throwable r3, String r4) {
        this.zza.zzd(r3);
        zzbeg r0 = zzbep.zzhO;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r3, r4);
        return;
    }

    @Deprecated
    public final void zzi(Object r2) {
        this.zza.zzc(r2);
    }

    @Deprecated
    public final void zzj(zzccr r2, zzccp r3) {
        zzcct r0 = new zzcct(this, r2, r3);
        zzgft.zzr(this.zza, r0, zzcci.zzf);
    }
}
