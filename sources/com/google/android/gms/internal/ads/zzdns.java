package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdns implements zzdaf {
    private final zzdlt zza;
    private final zzdly zzb;
    private final Executor zzc;
    private final Executor zzd;

    public zzdns(zzdlt r1, zzdly r2, Executor r3, Executor r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    static /* bridge */ /* synthetic */ void zza(zzdns r0, zzchd r1) {
        r0.zzb(r1);
    }

    private final void zzb(final zzchd r2) {
        Runnable r0 = new zzdnq(r2);
        this.zzc.execute(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        if (this.zzb.zzd() == false) goto L30;
        zzdlt r0 = this.zza;
        zzehg r1 = r0.zzu();
        if (r1 == null) goto L8;
    L16:
        if (r1 == null) goto L28;
        zzdlt r2 = this.zza;
        zzchd r3 = r2.zzr();
        zzchd r4 = r2.zzs();
        if (r3 != null) goto L23;
        if (r4 == null) goto L22;
        r3 = r4;
        goto L23
    L22:
        r3 = null;
    L23:
        if (r3 == null) goto L29;
        zzb(r3);
        return;
    L29:
        return;
    L28:
        return;
    L8:
        if (r0.zzw() == null) goto L16;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfi)).booleanValue() == false) goto L16;
        zzdlt r5 = this.zza;
        com.google.common.util.concurrent.m r6 = r5.zzw();
        zzccn r7 = r5.zzp();
        if (r6 == null) goto L26;
        if (r7 == null) goto L27;
        zzgft.zzr(zzgft.zzl(new com.google.common.util.concurrent.m[]{r6, r7}), new zzdnr(this), this.zzd);
        return;
    L27:
        return;
    L26:
        return;
    }
}
