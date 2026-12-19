package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfdq implements zzfek {
    private final zzfek zza;
    private final zzfek zzb;
    private final zzfjy zzc;
    private final String zzd;
    private zzcys zze;
    private final Executor zzf;

    public zzfdq(zzfek r1, zzfek r2, zzfjy r3, String r4, Executor r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzf = r5;
    }

    private final com.google.common.util.concurrent.m zzg(zzfjl r3, zzfel r4) {
        zzcys r0 = r3.zza;
        this.zze = r0;
        if (r3.zzc != null) goto L5;
        r0.zzb().zzl(r3.zzb);
        zzfek r1 = this.zza;
        zzfea r2 = (zzfea) r1;
        return r2.zzb(r4, null, r3.zza);
    L5:
        if (r0.zzf() == null) goto L8;
        r3.zzc.zzo().zzl(r3.zza.zzf());
    L8:
        return zzgft.zzh(r3.zzc);
    }

    public final synchronized zzcys zza() {
        monitor-enter(this);
        zzcys r0 = this.zze;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(zzfel r9, zzfdp r10, zzfej r11, zzcys r12, zzfdv r13) throws Exception {
        if (r13 == null) goto L12;
        zzfdp r14 = new zzfdp(r10.zza, r10.zzb, r10.zzc, r10.zzd, r10.zze, r10.zzf, r13.zza);
        if (r13.zzc == null) goto L7;
        this.zze = null;
        this.zzc.zze(r14);
        return zzg(r13.zzc, r9);
    L7:
        com.google.common.util.concurrent.m r0 = this.zzc.zza(r14);
        if (r0 == null) goto L11;
        this.zze = null;
        return zzgft.zzn(r0, new zzfdm(this), this.zzf);
    L11:
        this.zzc.zze(r14);
        r9 = new zzfel(r9.zzb, r13.zzb);
    L12:
        com.google.common.util.concurrent.m r15 = ((zzfea) this.zza).zzb(r9, r11, r12);
        this.zze = r12;
        return r15;
    }

    @Override // com.google.android.gms.internal.ads.zzfek
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.m zzc(zzfel r1, zzfej r2, Object r3) {
        return zzf(r1, r2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfek
    public final /* bridge */ /* synthetic */ Object zzd() {
        return zza();
    }

    final /* synthetic */ com.google.common.util.concurrent.m zze(zzfjv r5) throws Exception {
        if (r5 == null) goto L10;
        if (r5.zza == null) goto L10;
        zzfjx r0 = r5.zzb;
        if (r0 == null) goto L10;
        zzbdv.zzb.zzc r1 = zzbdv.zzb.zzd();
        zzbdv.zzb.zza.C0354zza r2 = zzbdv.zzb.zza.zza();
        r2.zzf(zzbdv.zzb.zzd.zzb);
        r2.zzh(zzbdv.zzb.zze.zzi());
        r1.zzd(r2);
        zzbdv.zzb r3 = r1.zzbn();
        r5.zza.zza.zzb().zzc().zzm(r3);
        return zzg(r5.zza, ((zzfdp) r0).zzb);
    L10:
        throw new zzdzd(1, "Empty prefetch");
    }

    public final synchronized com.google.common.util.concurrent.m zzf(final zzfel r17, final zzfej r18, zzcys r19) {
        monitor-enter(this);
        zzcyr r1 = r18.zza(r17.zzb);     // Catch: Throwable -> L15
        r1.zza(new zzfdr(this.zzd));     // Catch: Throwable -> L15
        final zzcys r6 = (zzcys) r1.zzh();     // Catch: Throwable -> L15
        r6.zzg();     // Catch: Throwable -> L15
        r6.zzg();     // Catch: Throwable -> L15
        com.google.android.gms.ads.internal.client.zzl r2 = r6.zzg().zzd;     // Catch: Throwable -> L15
        if (r2.zzs == null) goto L7;
    L12:
        this.zze = r6;     // Catch: Throwable -> L15
        com.google.common.util.concurrent.m r0 = ((zzfea) this.zza).zzb(r17, r18, r6);     // Catch: Throwable -> L15
        monitor-exit(this);
        return r0;
    L7:
        if (r2.zzx != null) goto L12;
        zzfho r3 = r6.zzg();     // Catch: Throwable -> L15
        com.google.android.gms.ads.internal.client.zzl r11 = r3.zzd;     // Catch: Throwable -> L15
        String r12 = r3.zzf;     // Catch: Throwable -> L15
        com.google.android.gms.ads.internal.client.zzw r14 = r3.zzj;     // Catch: Throwable -> L15
        final zzfdp r4 = new zzfdp(r18, r17, r11, r12, this.zzf, r14, null);     // Catch: Throwable -> L15
        com.google.common.util.concurrent.m r5 = zzgft.zzn(zzgfk.zzu(((zzfdw) this.zzb).zzb(r17, r18, r6)), new zzfdn(this, r17, r4, r18, r6), this.zzf);     // Catch: Throwable -> L15
        monitor-exit(this);
        return r5;
    L15:
        th = move-exception;
        throw th;
    }
}
