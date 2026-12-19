package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzfeg {
    private final zzfjc zza;
    private final zzcys zzb;
    private final Executor zzc;
    private zzfef zzd;

    public zzfeg(zzfjc r1, zzcys r2, Executor r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ zzfef zza(zzfeg r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzfjm zzb(zzfeg r0) {
        return r0.zze();
    }

    static /* bridge */ /* synthetic */ void zzd(zzfeg r0, zzfef r1) {
        r0.zzd = r1;
    }

    @Deprecated
    private final zzfjm zze() {
        zzfho r0 = this.zzb.zzg();
        com.google.android.gms.ads.internal.client.zzl r1 = r0.zzd;
        String r2 = r0.zzf;
        com.google.android.gms.ads.internal.client.zzw r3 = r0.zzj;
        return this.zza.zzc(r1, r2, r3);
    }

    public final com.google.common.util.concurrent.m zzc() {
        zzfef r0 = this.zzd;
        if (r0 != null) goto L11;
        if (((Boolean) zzbgr.zza.zze()).booleanValue() == true) goto L7;
        zzfef r1 = new zzfef(null, zze(), null);
        this.zzd = r1;
        com.google.common.util.concurrent.m r2 = zzgft.zzh(r1);
    L9:
        return zzgft.zzm(r2, new zzfeb(), this.zzc);
    L7:
        zzcys r3 = this.zzb;
        zzfjc r4 = this.zza;
        r2 = zzgft.zze(zzgft.zzm(zzgfk.zzu(r3.zzb().zze(r4.zza())), new zzfed(this), this.zzc), zzebh.class, new zzfec(this), this.zzc);
        goto L9
    L11:
        return zzgft.zzh(r0);
    }
}
