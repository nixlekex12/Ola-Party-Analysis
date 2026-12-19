package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzejf implements zzehl {
    private final zzctg zza;
    private final zzeim zzb;
    private final zzgge zzc;
    private final zzczn zzd;
    private final ScheduledExecutorService zze;
    private final zzdux zzf;

    public zzejf(zzctg r1, zzeim r2, zzczn r3, ScheduledExecutorService r4, zzgge r5, zzdux r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzc = r5;
        this.zzf = r6;
    }

    static /* bridge */ /* synthetic */ zzctg zzd(zzejf r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzczn zze(zzejf r0) {
        return r0.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(final zzfhf r2, final zzfgt r3) {
        Callable r0 = new zzejd(this, r2, r3);
        return this.zzc.zzb(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r7, zzfgt r8) {
        zzbjm r0 = r7.zza.zza.zza();
        boolean r9 = this.zzb.zzb(r7, r8);
        zzbeg r10 = zzbep.zzlV;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue() == false) goto L12;
        zzdux r11 = this.zzf;
        String r2 = "1";
        if (r0 == null) goto L7;
        Object r4 = "1";
    L8:
        r11.zzb().put("has_dbl", r4);
        zzdux r12 = this.zzf;
        if (true == r9) goto L11;
        r2 = "0";
    L11:
        r12.zzb().put("crdb", r2);
        goto L12
    L7:
        r4 = "0";
    L12:
        if (r0 == null) goto L15;
        if (r9 == false) goto L17;
        return true;
    L17:
        return false;
    L15:
        return false;
    }

    final /* synthetic */ zzcsf zzc(final zzfhf r5, final zzfgt r6) throws Exception {
        zzcvf r0 = new zzcvf(r5, r6, null);
        zzctx r1 = new zzctx(r5.zza.zza.zza(), new zzejc(this, r5, r6));
        return this.zza.zzb(r0, r1).zza();
    }

    final /* synthetic */ void zzf(zzfhf r4, zzfgt r5) {
        zzgft.zzr(zzgft.zzo(this.zzb.zza(r4, r5), r5.zzS, TimeUnit.SECONDS, this.zze), new zzeje(this), this.zzc);
    }
}
